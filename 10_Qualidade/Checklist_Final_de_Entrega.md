# Checklist Final de Entrega (item 22 do Anexo I)

Conferido com os arquivos do repositório `A3-folha-pagamento-gqs` (branch `main`) e com os arquivos preparados para a A3.

Legenda: **[x]** pronto e no repositório | **[~]** preparado, mas ainda não está no repositório ou está incompleto | **[ ]** falta.

## Documentação

| | Item | Onde está | Situação |
|---|---|---|---|
| [x] | Documento de Visão | `01_Requisitos/Documento de Visão.pdf` | Completo (objetivo, escopo, premissas, restrições, benefícios e stakeholders). |
| [x] | ERS | `01_Requisitos/ERS + Matriz de Rastreabilidade.pdf` | Completa. A coluna Status da matriz está toda "Pendente": atualizar no fim (NC11). |
| [~] | Casos de Uso | `02_Analise/Diagrama casos de Uso.png` | Diagrama com UC01 a UC06. A tabela do Anexo I foi preparada em `02_Analise/Casos_de_Uso.md`. |
| [x] | Diagramas UML | `03_Projeto/` | Classes, sequência (cadastrar colaborador e gerar folha) e camadas. |
| [x] | Documento de Arquitetura | `03_Projeto/Documento de Arquitetura.pdf` | Completo. Ajustar o nome do pacote `interface` (NC06). |
| [x] | PGQ | `10_Qualidade/Plano de Garantia da Qualidade.pdf` | Completo. |
| [x] | Plano de Testes | `04_Testes/Plano de Testes.pdf` | Completo. Alinhar o CT031 e incluir o CT028 (NC07 e NC08). |
| [x] | Casos de Teste | `04_Testes/Casos de Teste.pdf` | 31 casos (CT001 a CT031). |
| [~] | Registro de Defeitos | `10_Qualidade/Registro_de_Defeitos.md` (preparado) | 6 defeitos corrigidos. Faltam os defeitos que os testes encontrarem. |
| [ ] | Relatório Final de Qualidade | — | Depende dos resultados dos testes e da cobertura. |

## Produto

| | Item | Onde está | Situação |
|---|---|---|---|
| [~] | Código-fonte | `05_Codigo_Fonte` | O repositório tem a versão inicial (4 classes de colaborador e `Main`, sem pacotes, banco ou testes). A versão da A3 (projeto Maven, pacotes `modelo`, `servico`, `repositorio` e `ui`, testes) está preparada e **ainda não foi enviada**. |
| [~] | Banco de Dados | `06_Banco_Dados` | A pasta só tem README. Os scripts `01_criar_tabela.sql` e `02_massa_teste.sql` estão preparados. |
| [ ] | Executável | `07_Executavel` | A pasta só tem README. O `.jar` é gerado pelo GitHub Actions depois do envio. |

## Cliente

| | Item | Onde está | Situação |
|---|---|---|---|
| [~] | Manual do Usuário | `08_Manuais/Manual_do_Usuario.md` (preparado) | Falta inserir os prints. |
| [~] | Manual Técnico | `08_Manuais/Manual_Tecnico.md` (preparado) | Pronto para revisão da dupla. |
| [ ] | Termo de Homologação | `09_Homologacao` | Só pode ser preenchido depois dos testes de aceitação, com data e assinaturas. |

## Outros entregáveis do enunciado

| | Item | Situação |
|---|---|---|
| [ ] | Planejamento do Projeto (A1, item 5.8: EAP, cronograma e responsáveis) | O README diz que está na raiz, mas o arquivo **não está no repositório** (NC09). Vale 5 pontos na A1. |
| [~] | Testes unitários, de integração e de aceitação (A3, itens 6.3 a 6.5) | Código dos testes preparado e `04_Testes/Execucao_Casos_de_Teste.md` para registrar a execução. Falta executar e anexar os relatórios. |
| [~] | Relatório de Revisão Técnica (A3, item 6.8) | `10_Qualidade/Relatorio_de_Revisao_Tecnica.md` preparado. Falta a data e anexar o resultado do GitHub Actions. |
| [ ] | Métricas e Indicadores (A3, item 6.7) | Dependem da cobertura e dos casos aprovados. |
| [ ] | Apresentação (`11_Apresentacao`) | Só tem README. |

## Resumo

| Grupo | Itens | Prontos no repositório | Preparados, falta enviar ou completar | Faltam |
|---|---|---|---|---|
| Documentação | 10 | 7 | 2 | 1 |
| Produto | 3 | 0 | 2 | 1 |
| Cliente | 3 | 0 | 2 | 1 |

## Próximos passos

1. Enviar os arquivos preparados por uma branch e um pull request (PGQ, seção 3) e apagar do repositório os 5 `.java` antigos de `05_Codigo_Fonte`, que passam a existir dentro de `src/main/java`.
2. Conferir o resultado do GitHub Actions: testes, cobertura (meta de 80%) e o `.jar`. Copiar o `.jar` para `07_Executavel`.
3. Executar os casos de teste de sistema, tirar os prints e preencher `Execucao_Casos_de_Teste.md`.
4. Corrigir os documentos da A1 apontados em NC06 a NC09 e NC11.
5. Preencher o Termo de Homologação, o Relatório Final e as métricas.
