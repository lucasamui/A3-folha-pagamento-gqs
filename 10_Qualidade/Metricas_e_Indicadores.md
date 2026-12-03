# Métricas e Indicadores de Qualidade

| Item | Informação |
|---|---|
| Projeto | Sistema de Folha de Pagamento |
| Data da medição | 30/11/2026 (atualizada em 03/12/2026, depois das correções da avaliação) |
| Fonte | Execução do GitHub Actions na branch `main` (JUnit 5 e JaCoCo) e execução manual pelo menu |

## 1. Metas do PGQ

| Métrica | Meta | Resultado | Situação |
|---|---|---|---|
| Cobertura de testes (linhas) | 80% | 92,2% (447 de 485 linhas) | Atingida |
| Defeitos críticos em aberto | 0 | 0 | Atingida |
| Requisitos atendidos | 100% | 100%: 22 de 22 requisitos do cliente e 4 de 4 decisões da equipe (ver seção 7) | Atingida |

## 2. Testes automatizados

| Classe de teste | Nível | Testes | Aprovados |
|---|---|---|---|
| ColaboradorTest | Unitário | 32 | 32 |
| CasosUnitariosTest | Unitário | 15 | 15 |
| FolhaPagamentoTest | Unitário | 10 | 10 |
| ColaboradorRepositorioTest | Integração | 17 | 17 |
| CasosIntegracaoTest | Integração | 5 | 5 |
| FolhaPagamentoIntegracaoTest | Integração | 7 | 7 |
| MenuTest | Sistema | 13 | 13 |
| CasosSistemaTest | Sistema | 11 | 11 |
| **Total** | | **110** | **110** |

São 57 testes unitários, 29 de integração e 24 de sistema. Nenhum teste falhou, deu erro ou foi ignorado. Em 30/11/2026 eram 95. Os 15 novos cobrem a comissão acima de 100% (regressão), a folha individual, valores tão altos que estourariam o cálculo e falhas de acesso ao banco (arquivo que não é banco, banco fechado, gravação recusada e tipo desconhecido gravado no banco).

## 3. Cobertura por pacote

Medição do GitHub Actions em 03/12/2026, no pull request das correções (run #25; em 30/11/2026 eram 86,7% das linhas e 89,0% dos ramos). Os relatórios estão em `04_Testes/Relatorios_Execucao`.

| Pacote | Linhas cobertas | Cobertura de linhas | Cobertura de ramos (if/else) |
|---|---|---|---|
| modelo | 101 de 101 | 100% | 93,8% |
| servico | 83 de 83 | 100% | 100% |
| ui | 147 de 174 | 84,5% | 83,1% |
| repositorio | 116 de 127 | 91,3% | 96,2% |
| **Total** | **447 de 485** | **92,2%** | **90,4%** |

Com os testes de falha do banco, o pacote `repositorio` passou de 76,4% para 91,3% das linhas. Das 38 linhas que ficaram de fora, 10 são da classe `Main`, que só abre o banco e chama o menu; 17 são do `Menu`, em caminhos de leitura de dados pouco usados; e 11 são do `repositorio`, em erros raros como falha ao fechar o banco ou ao ler o script de criação da tabela. As regras de negócio e os cálculos (`modelo` e `servico`) estão com 100% das linhas cobertas.

## 4. Casos de teste

| Indicador | Quantidade |
|---|---|
| Planejados | 32 |
| Executados | 32 |
| Aprovados | 32 |
| Reprovados | 0 |
| Bloqueados | 0 |

Os 31 casos com teste automatizado foram aprovados. O CT010 mudou de resultado esperado (agora aceita 150%) e o CT032 (folha individual) foi incluído em 03/12/2026. Os casos de nível Sistema também foram executados à mão pelo menu, com prints em `04_Testes/Evidencias`. O CT019 é só manual e foi aprovado pelos prints dos cadastros.

## 5. Defeitos

| Indicador | Quantidade |
|---|---|
| Defeitos encontrados | 6 |
| Defeitos corrigidos | 6 |
| Defeitos em aberto | 0 |
| Críticos | 0 |
| Altos | 1 (BUG004, corrigido) |
| Médios | 3 (BUG001, BUG002 e BUG003, corrigidos) |
| Baixos | 2 (BUG005 e BUG006, corrigidos) |

Todos os defeitos foram encontrados na revisão do código contra a ERS e o PGQ, antes da execução dos testes. A execução final não encontrou defeito novo. O BUG003 teve a restrição revertida em 03/12/2026 (ver o Registro de Defeitos), mas continua contando aqui porque foi encontrado e tratado no período medido.

## 6. Densidade de defeitos

**Fórmula:** densidade = defeitos encontrados ÷ tamanho do código em KLOC (1 KLOC = 1.000 linhas de código).

| Item | Valor |
|---|---|
| Defeitos | 6 (BUG001 a BUG006, do Registro de Defeitos) |
| Tamanho | 797 linhas de código = 0,797 KLOC |
| Como o tamanho foi medido | Arquivos `.java` de `05_Codigo_Fonte/src/main/java` (10 classes), contando só as linhas com código: sem linhas em branco, comentários e Javadoc. Contando tudo, são 1.230 linhas. Medido na versão avaliada (commit `914928b`). |
| Período | Da revisão do código da A3 até a execução final de 30/11/2026 |
| Escopo | Só o código de produção. Testes, scripts SQL e documentos ficam de fora. |
| **Resultado** | **6 ÷ 0,797 ≈ 7,5 defeitos/KLOC** |

Dos seis defeitos, dois (BUG005, mensagens sem padrão, e BUG006, falta de Javadoc) são de padrão de código e não mudam o funcionamento. Contando só os quatro que afetavam o funcionamento (BUG001 a BUG004), a densidade fica em 4 ÷ 0,797 ≈ 5,0 defeitos/KLOC.

Depois das correções de 03/12/2026, o código de produção passou para 824 linhas (0,824 KLOC). A reexecução dos testes não encontrou defeito novo.

## 7. Requisitos

Os 26 itens da ERS não vêm todos do cliente. A tabela separa o que foi pedido no levantamento do cliente (T1) do que a equipe decidiu na A1 para fechar lacunas.

| Origem | Itens | Total | Atendidos |
|---|---|---|---|
| Cliente (T1) | RF001 a RF010, RN001 a RN008, RNF001 a RNF004 | 22 | 22 |
| Decisão da equipe (A1) | RN009 a RN012 | 4 | 4 |
| **Total** | | **26** | **26** |

- O RF010 (resumo por tipo) vem do "Relatório Resumido" do T1, que o cliente deixou como extensão recomendada.
- As decisões da equipe são: RN009 (percentual da comissão), RN010 (arredondamento em duas casas), RN011 (matrícula só inteira e maior que zero) e RN012 (quantidade produzida só inteira).
- A RN010, a RN011 e a RN012 são mais restritivas do que o pedido do cliente e **ainda não foram validadas com ele**. Ficam como pendência para a próxima conversa com o cliente: se ele não concordar, a regra é retirada, como foi feito com o teto da RN009.
- A RN009 foi revisada em 03/12/2026: antes limitava o percentual a 100; agora o percentual não tem limite máximo, como o cliente pede.
- A medição de 30/11/2026 contou 26 de 26, mas o cliente pede folha individual e consolidada (escopo e critérios de aceitação do T1) e só a consolidada existia. A folha individual entrou em 03/12/2026 (opção 7, CT032), dentro do RF007.

A situação de cada requisito está na matriz do Relatório Final de Qualidade.
