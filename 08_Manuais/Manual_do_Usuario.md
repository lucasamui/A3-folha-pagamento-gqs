# Manual do Usuário - Sistema de Folha de Pagamento

## 1. Introdução

O sistema permite cadastrar colaboradores de três tipos, consultar, alterar e excluir seus dados, gerar a folha de pagamento, emitir a folha de um colaborador só e emitir um resumo por tipo. Os dados ficam gravados em um arquivo e continuam disponíveis depois que o sistema é fechado.

| Tipo | Como o salário final é calculado |
|---|---|
| Padrão | Salário base |
| Comissionado | Salário base + valor das vendas × percentual ÷ 100 |
| Produção | Salário base + quantidade produzida × valor por unidade |

O salário final é sempre calculado pelo sistema e nunca é digitado.

## 2. Instalação

**O que é necessário:** Java 17 ou superior instalado no computador. Para conferir, abra o Prompt de Comando e digite `java -version`.

**Passos:**

1. Copie o arquivo `folha-pagamento.jar` (pasta `07_Executavel`) para uma pasta do computador, por exemplo `C:\FolhaPagamento`.
2. Abra o Prompt de Comando nessa pasta.
3. Execute: `java -jar folha-pagamento.jar`

> Para gerar o `.jar` a partir do código-fonte, veja o Manual Técnico (seção 5).

## 3. Configuração

Não há nada para configurar. Na primeira execução o sistema cria sozinho o arquivo de dados `folha_pagamento.db` **na pasta de onde o comando foi executado**.

- Para trabalhar sempre com os mesmos dados, execute o sistema sempre da mesma pasta.
- Para fazer uma cópia de segurança, feche o sistema e copie o arquivo `folha_pagamento.db`.
- Para começar do zero, feche o sistema e apague o arquivo `folha_pagamento.db`.

## 4. Operação

Ao abrir, o sistema mostra o menu principal. Digite o número da opção e pressione ENTER.

```
1 - Cadastrar colaborador
2 - Consultar colaboradores
3 - Alterar colaborador
4 - Excluir colaborador
5 - Gerar folha de pagamento
6 - Emitir resumo da folha
7 - Emitir folha individual
0 - Sair
```

![Menu principal](../04_Testes/Evidencias/01_CT024_folha_vazia.png)

### Regras para digitar os valores

| Campo | Regra |
|---|---|
| Matrícula | Número inteiro maior que zero, sem letras. Não pode repetir. |
| Nome | Obrigatório (não pode ficar vazio nem só com espaços). |
| Valores em dinheiro | Use vírgula ou ponto para os centavos, sem separador de milhar. Exemplos: `2500`, `2500,50`, `4.5`. Não podem ser negativos. |
| Percentual de comissão | Não pode ser negativo e não tem limite máximo. O número 5 representa 5% e 150 representa 150%. |
| Quantidade produzida | Número inteiro (não aceita `10,5`). Não pode ser negativa. |

Se algum valor for inválido, o sistema mostra uma mensagem explicando o problema. Quando o campo é numérico, o sistema pede o valor de novo; nos demais casos volta ao menu. Nada é gravado com dados inválidos e o sistema não fecha por causa de um erro de digitação.

### 4.1 Cadastrar colaborador (opção 1)

1. Escolha o tipo: `1` Padrão, `2` Comissionado ou `3` Produção.
2. Informe matrícula, nome e salário base.
3. Para **Comissionado**, informe o valor das vendas e o percentual de comissão.
4. Para **Produção**, informe a quantidade produzida e o valor por unidade.
5. O sistema confirma com **"Colaborador cadastrado com sucesso."**

Se a matrícula já existir, o sistema avisa **"Matrícula já cadastrada"** logo depois que ela é digitada e não pede os outros dados.

![Cadastro de um colaborador do tipo Comissionado](../04_Testes/Evidencias/03_CT002_cadastro_comissionado.png)

### 4.2 Consultar colaboradores (opção 2)

- Pressione ENTER sem digitar nada para listar **todos** os colaboradores.
- Ou digite uma matrícula para ver **um** colaborador.

A consulta mostra matrícula, nome, tipo, salário base, os dados do tipo (vendas e comissão, ou quantidade e valor por unidade) e o salário final calculado. Sem nenhum colaborador, o sistema avisa **"Não há colaboradores cadastrados."**

![Consulta de todos os colaboradores](../04_Testes/Evidencias/05_CT020_consulta.png)

### 4.3 Alterar colaborador (opção 3)

1. Informe a matrícula.
2. O sistema mostra os dados atuais e pede os novos valores. Pressione ENTER para **manter** o valor atual.
3. Matrícula e nome não podem ser alterados.
4. O sistema confirma com **"Colaborador alterado com sucesso."**

### 4.4 Excluir colaborador (opção 4)

Informe a matrícula. O sistema confirma com **"Colaborador excluído com sucesso."** O colaborador deixa de aparecer na consulta e na folha. Atenção: a exclusão não pode ser desfeita.

### 4.5 Sair (opção 0)

Encerra o sistema. Os dados já estão gravados.

## 5. Relatórios

### 5.1 Folha de pagamento (opção 5)

Mostra uma linha por colaborador, com matrícula, nome, tipo, salário base, adicionais (comissão ou produtividade) e salário final, e o total geral da folha. Sem colaboradores cadastrados, o sistema avisa **"Não há colaboradores cadastrados."**

```
===== FOLHA DE PAGAMENTO =====
Matrícula  Nome                      Tipo             Salário base      Adicionais   Salário final
1          João Silva                Padrão            R$ 2.000,00         R$ 0,00     R$ 2.000,00
2          Maria Santos              Comissionado      R$ 2.500,00       R$ 500,00     R$ 3.000,00
3          Pedro Souza               Produção          R$ 2.000,00       R$ 675,00     R$ 2.675,00
TOTAL GERAL: R$ 7.675,00
```

![Folha de pagamento](../04_Testes/Evidencias/06_CT023_CT025_folha.png)

### 5.2 Resumo da folha (opção 6)

Mostra a quantidade de colaboradores, o total pago por tipo e o total geral.

```
===== RESUMO DA FOLHA =====
Colaboradores: 3
Padrão: 1 colaborador(es) - R$ 2.000,00
Comissionado: 1 colaborador(es) - R$ 3.000,00
Produção: 1 colaborador(es) - R$ 2.675,00
TOTAL GERAL: R$ 7.675,00
```

Os valores em dinheiro aparecem em reais, arredondados em duas casas decimais.

![Resumo da folha](../04_Testes/Evidencias/07_CT026_resumo.png)

### 5.3 Folha individual (opção 7)

Mostra a folha de um colaborador só. Digite a matrícula e o sistema mostra matrícula, nome, tipo, salário base, adicionais e salário final.

```
===== FOLHA INDIVIDUAL =====
Matrícula: 2
Nome: Maria Santos
Tipo: Comissionado
Salário base: R$ 2.500,00
Adicionais: R$ 500,00
Salário final: R$ 3.000,00
```

Se a matrícula não estiver cadastrada, o sistema avisa **"Nenhum colaborador cadastrado com a matrícula 99."** (com o número digitado). Se for digitado algo que não é número, avisa **"Matrícula inválida."** e volta ao menu.

![Folha individual](../04_Testes/Evidencias/11_CT032_folha_individual.png)

## 6. Solução de problemas

| Problema | O que fazer |
|---|---|
| `'java' não é reconhecido como um comando` | Instale o Java 17 ou superior e abra um novo Prompt de Comando. |
| "Valores muito altos: o salário final passa do limite..." | Os valores digitados são grandes demais para o cálculo. Confira se não sobrou algum dígito a mais. |
| Acentos aparecem trocados por símbolos | Execute `chcp 65001` e depois `java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -jar folha-pagamento.jar`. |
| "Matrícula já cadastrada" | A matrícula já existe. Use outra ou consulte o colaborador existente. |
| "Valor inválido. Digite um número..." | Digite apenas números (vírgula ou ponto para centavos), sem letras nem símbolos. |
| "Erro: Não foi possível abrir o banco de dados." | Verifique se a pasta permite gravação e se o sistema já não está aberto em outra janela. |
| Os colaboradores sumiram | O sistema foi executado em outra pasta e criou outro arquivo `folha_pagamento.db`. Execute da pasta original. |
