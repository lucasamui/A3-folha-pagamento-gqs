# Manual Técnico - Sistema de Folha de Pagamento

## 1. Arquitetura

O sistema segue a arquitetura em camadas do Documento de Arquitetura (`03_Projeto/Diagrama de Camadas.png`):

```
Administrador --> Interface (menu no console) --> Negócio (Colaborador e subclasses, FolhaPagamento)
                        |                                   |
                        +---- cadastro e consulta ---------> Persistência (ColaboradorRepositorio, JDBC) --> SQLite (folha_pagamento.db)
```

| Camada (Arquitetura) | Pacote | Classes | Responsabilidade |
|---|---|---|---|
| Interface | `ui` | `Main`, `Menu` | Menu numerado: lê as digitações, valida o formato e mostra mensagens e relatórios. |
| Negócio | `modelo` | `Colaborador`, `ColaboradorPadrao`, `ColaboradorComissionado`, `ColaboradorProducao`, `Moeda` | Guardar os dados, validar e calcular o salário de cada tipo. |
| Negócio | `servico` | `FolhaPagamento` | Gerar a folha, calcular o total geral e o total por tipo. |
| Persistência | `repositorio` | `ColaboradorRepositorio`, `RepositorioException` | Salvar, alterar, excluir e buscar colaboradores no banco. |

No cadastro e na consulta, a interface chama o repositório direto, depois de o próprio colaborador validar os seus dados. Na folha e no resumo, a interface passa pela `FolhaPagamento`, que busca os colaboradores no repositório e faz as contas.

> **Sobre o nome do pacote da interface:** o Documento de Arquitetura chama o pacote de `interface`, mas essa é uma palavra reservada do Java e não pode ser nome de pacote. No código o pacote se chama `ui`.

## 2. Tecnologias

| Item | Tecnologia |
|---|---|
| Linguagem | Java 17 |
| Interface | Console (`Scanner`) |
| Persistência | JDBC com SQLite (`org.xerial:sqlite-jdbc` 3.46.1.3) |
| Build | Maven |
| Testes | JUnit 5 (5.10.2) |
| Cobertura | JaCoCo (0.8.12) |
| Executável | `maven-shade-plugin` (3.5.2): gera um `.jar` com as dependências |
| Integração contínua | GitHub Actions (`.github/workflows/ci.yml`) |

## 3. Modelo de dados

Tabela única `colaborador` no arquivo `folha_pagamento.db`. A coluna `tipo` indica o tipo; as colunas que não se aplicam ao tipo ficam vazias (`NULL`). O script é `06_Banco_Dados/01_criar_tabela.sql`. O Maven o inclui dentro do `.jar` e o sistema o executa na primeira execução para criar a tabela.

| Coluna | Tipo | Regra | Usada por |
|---|---|---|---|
| `matricula` | INTEGER | Chave primária, maior que zero (RN001, RN011) | todos |
| `nome` | TEXT | Obrigatório (RN002) | todos |
| `tipo` | TEXT | `PADRAO`, `COMISSIONADO` ou `PRODUCAO` | todos |
| `salario_base` | REAL | Não negativo (RN003) | todos |
| `valor_vendas` | REAL | Não negativo (RN004) | Comissionado |
| `percentual_comissao` | REAL | Não negativo, sem limite máximo (RN005, RN009) | Comissionado |
| `quantidade_produzida` | INTEGER | Inteiro, não negativo (RN006, RN012) | Produção |
| `valor_por_unidade` | REAL | Não negativo (RN007) | Produção |

O salário final **não** é gravado: é sempre calculado (RN008).

## 4. Estrutura do código

```
05_Codigo_Fonte/
├── pom.xml
├── src/main/java/
│   ├── modelo/        Colaborador (abstrata), ColaboradorPadrao, ColaboradorComissionado,
│   │                  ColaboradorProducao, Moeda
│   ├── servico/       FolhaPagamento
│   ├── repositorio/   ColaboradorRepositorio, RepositorioException
│   └── ui/            Main, Menu
└── src/test/java/
    ├── modelo/ servico/ repositorio/ ui/   testes por classe
    └── casosdeteste/                       CasosUnitariosTest, CasosIntegracaoTest, CasosSistemaTest (CT001 a CT032)
```

Os métodos de `ColaboradorRepositorio` seguem o Diagrama de Classes: `salvar`, `alterar`, `excluir`, `buscarPorMatricula` (devolve `null` se não existir), `listarTodos` e `existeMatricula`. `FolhaPagamento` oferece `gerarFolha()`, `calcularTotal()`, `calcularTotalPorTipo()`, `contarColaboradores()` e `formatarFolhaIndividual(matricula)`, que monta a folha de um colaborador só (opção 7 do menu). Ela também tem versões estáticas que recebem uma lista, usadas nos testes unitários sem banco.

## 5. Build e deploy

Dentro de `05_Codigo_Fonte` (requer JDK 17+ e Maven 3.8+):

| Objetivo | Comando | Resultado |
|---|---|---|
| Testes e cobertura | `mvn test` | Resultado dos testes; relatório em `target/site/jacoco/index.html` |
| Gerar o executável | `mvn package` | `target/folha-pagamento.jar` |
| Executar | `java -jar target/folha-pagamento.jar` | Menu no console; cria `folha_pagamento.db` na pasta atual |

O Maven precisa de acesso à pasta `06_Banco_Dados` (ao lado de `05_Codigo_Fonte`) para empacotar o script do banco. Para entregar, copie o `.jar` para `07_Executavel`. O deploy é só copiar o `.jar`; o banco é criado sozinho.

O GitHub Actions faz esse mesmo processo a cada envio ao repositório e guarda os relatórios de teste, a cobertura e o `.jar`.

## 6. Dependências

Declaradas no `pom.xml`: `sqlite-jdbc` (incluída no `.jar`) e `junit-jupiter` (somente testes). O Maven baixa tudo na primeira execução, então é preciso ter internet nessa etapa.

## 7. Manutenção

### 7.1 Incluir um novo tipo de colaborador (RNF004)

1. Crie uma classe que herde de `Colaborador` e implemente `calcularSalario()` e `getTipo()`. Nenhuma classe de cálculo existente é alterada, e o novo tipo já entra na folha e no resumo.
2. Para **gravar** o tipo no banco: em `ColaboradorRepositorio`, acrescente o tipo em `codigoDoTipo` e em `mapear` (e em `preencherDados`, se houver campos novos). Até lá, o repositório recusa o tipo com a mensagem "O banco ainda não guarda o tipo…".
3. Atualize o `CHECK (tipo IN (...))` e as colunas em `06_Banco_Dados/01_criar_tabela.sql`. Bancos já criados precisam ser recriados ou migrados, porque `CREATE TABLE IF NOT EXISTS` não altera uma tabela existente.
4. Para cadastrar pelo menu, acrescente a opção em `Menu.cadastrar()`.
5. Escreva os testes do novo tipo.

### 7.2 Alterar uma regra

- Percentual de comissão: método `validarPercentual` (`ColaboradorComissionado`). Hoje só recusa valor negativo; o limite de 100 foi retirado em 03/12/2026 (RN009 revisada).
- Mensagens de validação: nas classes de `modelo`.
- Formato dos valores: classe `Moeda`.

### 7.3 Padrões (PGQ)

Java com base no Google Java Style Guide, nomes em português sem acento, atributos `private`, validação no construtor e nos `set`, Javadoc em toda classe e método público, números fixos em constantes. Alterações entram por pull request revisado pelo outro integrante, com mensagens `feat:`, `fix:`, `test:`, `docs:` ou `refactor:`.

## 8. Decisões e limitações conhecidas

- A matrícula é `int` (RN011) e a quantidade produzida é `int` (RN012).
- Valores em dinheiro usam `double`. O arredondamento em duas casas (RN010) é aplicado na **exibição**. Para um sistema real, o recomendado seria `BigDecimal`.
- O banco é um arquivo local SQLite: não foi pensado para vários usuários ao mesmo tempo (fora do escopo, conforme o Documento de Visão).
- Nome e matrícula não podem ser alterados depois do cadastro.
- Como o percentual de comissão não tem limite, valores absurdamente altos poderiam dar um salário infinito. O método `validarSalarioFinal()` (`Colaborador`) recusa esses valores no construtor e nos `set`, mantendo o valor anterior, e a `FolhaPagamento` recusa um total da folha infinito.
- A RN010, a RN011 e a RN012 foram decisões da equipe e ainda precisam ser validadas com o cliente.
