# Checklist Final de Entrega (item 22 do Anexo I)

Conferido em 30/11/2026 com os arquivos do repositório `A3-folha-pagamento-gqs` (branch `main`). Revisado em 03/12/2026 com as correções da avaliação (branch `correcoes-pos-avaliacao`).

Legenda: **[x]** pronto e no repositório.

## Documentação

| | Item | Onde está | Situação |
|---|---|---|---|
| [x] | Documento de Visão | `01_Requisitos/Documento de Visão.pdf` | Completo. |
| [x] | ERS | `01_Requisitos/ERS + Matriz de Rastreabilidade.pdf` | Completa. Matriz com todos os status em "OK" (NC11 corrigida). RN009 revisada e origem de cada requisito (cliente ou equipe) em 03/12/2026. |
| [x] | Casos de Uso | `02_Analise/Diagrama casos de Uso.png` e `02_Analise/Casos_de_Uso.md` | UC01 a UC06, com a tabela do Anexo I. |
| [x] | Diagramas UML | `03_Projeto` | Classes, sequência (cadastrar e gerar folha) e camadas. |
| [x] | Documento de Arquitetura | `03_Projeto/Documento de Arquitetura.pdf` | Completo. Pacote `ui` atualizado (NC06 corrigida). |
| [x] | PGQ | `10_Qualidade/Plano de Garantia da Qualidade.pdf` | Completo. |
| [x] | Plano de Testes | `04_Testes/Plano de Testes.pdf` | Completo. CT031 e CT028 alinhados (NC07 e NC08 corrigidas). |
| [x] | Casos de Teste | `04_Testes/Casos de Teste.pdf` | 32 casos (CT001 a CT032). CT010 revisado e CT032 incluído em 03/12/2026. |
| [x] | Registro de Defeitos | `10_Qualidade/Registro_de_Defeitos.md` | 6 defeitos, todos fechados. A execução final não encontrou defeito novo. |
| [x] | Relatório Final de Qualidade | `10_Qualidade/Relatorio_Final_de_Qualidade.md` | Situação dos requisitos, matriz atualizada, testes, métricas, evidências e conclusões. |

## Produto

| | Item | Onde está | Situação |
|---|---|---|---|
| [x] | Código-fonte | `05_Codigo_Fonte` | Projeto Maven com os pacotes `modelo`, `servico`, `repositorio` e `ui`, e 110 testes JUnit. |
| [x] | Banco de Dados | `06_Banco_Dados` | `01_criar_tabela.sql` e `02_massa_teste.sql`. |
| [x] | Executável | `07_Executavel/folha-pagamento.jar` | Gerado pelo GitHub Actions. Roda com `java -jar folha-pagamento.jar`. |

## Cliente

| | Item | Onde está | Situação |
|---|---|---|---|
| [x] | Manual do Usuário | `08_Manuais/Manual_do_Usuario.md` | Instalação, configuração, operação e relatórios, com prints. |
| [x] | Manual Técnico | `08_Manuais/Manual_Tecnico.md` | Arquitetura, modelo de dados, estrutura do código, dependências e manutenção. |
| [x] | Termo de Homologação | `09_Homologacao/Termo_de_Homologacao.md` | Homologado em 30/11/2026. |

## Outros entregáveis do enunciado

| | Item | Onde está |
|---|---|---|
| [x] | Planejamento do Projeto (A1, item 5.8) | `Planejamento do Projeto.pdf`, na raiz. |
| [x] | Testes unitários, de integração e de aceitação (A3, itens 6.3 a 6.5) | Código em `05_Codigo_Fonte/src/test`, relatórios em `04_Testes/Relatorios_Execucao` e execução dos 32 casos em `04_Testes/Execucao_Casos_de_Teste.md`, com prints em `04_Testes/Evidencias`. |
| [x] | Métricas e Indicadores (A3, item 6.7) | `10_Qualidade/Metricas_e_Indicadores.md`. Com densidade de defeitos (7,5 defeitos/KLOC). |
| [x] | Relatório de Revisão Técnica (A3, item 6.8) | `10_Qualidade/Relatorio_de_Revisao_Tecnica.md`. NC01 a NC12 corrigidas; NC13 registrada como melhoria; NC14 a NC17 (avaliação da A3) corrigidas em 03/12/2026. |
| [x] | Apresentação | Feita em aula. Os slides não ficam no repositório (ver `11_Apresentacao/README.md`). |

## Resumo

Todos os itens do checklist do Anexo I e dos entregáveis da A1 e da A3 estão no repositório.
