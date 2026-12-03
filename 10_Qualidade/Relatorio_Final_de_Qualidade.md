# Relatório Final de Qualidade

| Item | Informação |
|---|---|
| Projeto | Sistema de Folha de Pagamento |
| Equipe | Lucas Veras Amui e Peterson Luis Taborda Garcia |
| Data | 30/11/2026 (revisado em 03/12/2026, depois da avaliação da A3) |
| Versão avaliada | Branch `main` no GitHub, executável `07_Executavel/folha-pagamento.jar`. As correções de 03/12/2026 estão na branch `correcoes-pos-avaliacao`, enviadas por pull request. |

## 1. Resumo

| Indicador | Resultado |
|---|---|
| Cobertura | 92,2% das linhas e 90,4% dos ramos (meta do PGQ: 80%) |
| Defeitos | 6 encontrados, 6 corrigidos, nenhum em aberto e nenhum crítico |
| Casos Aprovados | 32 de 32 (100%) |
| Testes automatizados | 110 de 110 aprovados |
| Requisitos atendidos | 22 de 22 requisitos do cliente e 4 de 4 decisões da equipe |
| Densidade de defeitos | 7,5 defeitos/KLOC (6 defeitos em 0,797 KLOC) |

As três metas do PGQ foram atingidas: cobertura acima de 80%, nenhum defeito crítico e todos os requisitos atendidos.

## 2. Correções feitas depois da avaliação

A avaliação da A3 (30/11/2026) apontou quatro pontos e duas recomendações, tratados em 03/12/2026:

| Ponto da avaliação | O que foi feito |
|---|---|
| A comissão não podia passar de 100%, sem base nos requisitos do cliente. | Limite retirado. RN009, CT010 e BUG003 revisados. Teste de regressão com base R$ 1.000,00, vendas R$ 2.000,00 e 150%: adicional R$ 3.000,00 e final R$ 4.000,00, conferido no cadastro, no banco e na folha. |
| Faltava a folha individual, pedida pelo cliente. | Nova opção 7 no menu e método `formatarFolhaIndividual` na `FolhaPagamento`, com matrícula, nome, tipo, base, adicional e final. Matrícula inexistente mostra aviso. Novo CT032. |
| As Métricas não tinham a densidade de defeitos. | Incluída com fórmula, tamanho medido, período e escopo: 7,5 defeitos/KLOC. |
| O "26 de 26 requisitos" misturava pedidos do cliente com decisões da equipe. | Matriz abaixo com a coluna Origem. A RN010, a RN011 e a RN012 ficam registradas como pendentes de validação com o cliente. |
| Recomendação: proteger o cálculo contra estouro numérico. | Valores tão altos que o salário final ou o total da folha dariam infinito agora são recusados com mensagem, e o valor anterior é mantido. Testes em `ColaboradorTest` e `FolhaPagamentoTest`. |
| Recomendação: testar falhas de acesso ao banco. | Quatro testes novos em `ColaboradorRepositorioTest`: arquivo que não é banco, banco fechado, gravação recusada pelo banco e tipo desconhecido gravado no banco. |

## 3. Situação dos requisitos (Matriz de Rastreabilidade atualizada)

Resumo: 22 requisitos do cliente, todos atendidos, e 4 decisões da equipe, todas atendidas (a RN009 revisada). A RN010, a RN011 e a RN012 são mais restritivas do que o pedido do cliente e ainda precisam ser validadas com ele. Na versão de 30/11/2026 o RF007 estava incompleto, porque o cliente pede folha individual e consolidada e só a consolidada existia.

Coluna **Origem**: *Cliente* é o que foi pedido no levantamento (T1); *Equipe* é regra criada pela equipe na A1 para fechar lacunas.

| Requisito | Origem | Descrição resumida | Caso de Uso | Classe | Caso de Teste | Status |
|---|---|---|---|---|---|---|
| RF001 | Cliente | Cadastro de colaborador | UC01 | Colaborador | CT001, CT002, CT003 | OK |
| RF002 | Cliente | Cadastro do Padrão | UC01 | ColaboradorPadrao | CT001 | OK |
| RF003 | Cliente | Cadastro do Comissionado | UC01 | ColaboradorComissionado | CT002 | OK |
| RF004 | Cliente | Cadastro do Produção | UC01 | ColaboradorProducao | CT003 | OK |
| RF005 | Cliente | Consulta de colaboradores | UC02 | ColaboradorRepositorio | CT020 | OK |
| RF006 | Cliente | Cálculo do salário | UC03 | ColaboradorPadrao, ColaboradorComissionado, ColaboradorProducao | CT014, CT015, CT016, CT017 | OK |
| RF007 | Cliente | Geração da folha (geral e individual) | UC03 | FolhaPagamento | CT023, CT024, CT032 | OK |
| RF008 | Cliente | Total da folha | UC04 | FolhaPagamento | CT025 | OK |
| RF009 | Cliente | Inclusão, alteração, exclusão e consulta | UC01, UC02, UC05, UC06 | ColaboradorRepositorio | CT001, CT020, CT021, CT022 | OK |
| RF010 | Cliente | Resumo por tipo | UC04 | FolhaPagamento | CT026 | OK |
| RN001 | Cliente | Matrícula única | UC01 | ColaboradorRepositorio | CT004 | OK |
| RN002 | Cliente | Nome obrigatório | UC01, UC05 | Colaborador | CT005, CT006 | OK |
| RN003 | Cliente | Salário base não negativo | UC01, UC05 | Colaborador | CT007 | OK |
| RN004 | Cliente | Vendas não negativas | UC01, UC05 | ColaboradorComissionado | CT008 | OK |
| RN005 | Cliente | Percentual não negativo | UC01, UC05 | ColaboradorComissionado | CT009 | OK |
| RN006 | Cliente | Quantidade não negativa | UC01, UC05 | ColaboradorProducao | CT011 | OK |
| RN007 | Cliente | Valor por unidade não negativo | UC01, UC05 | ColaboradorProducao | CT012 | OK |
| RN008 | Cliente | Salário final calculado pelo sistema | UC03 | Colaborador | CT019 | OK |
| RN009 | Equipe | Percentual sem limite máximo (revisada em 03/12/2026; antes era de 0 a 100) | UC01, UC05 | ColaboradorComissionado | CT010, CT015 | OK |
| RN010 | Equipe | Arredondamento em duas casas | UC03, UC04 | Colaborador | CT018 | OK |
| RN011 | Equipe | Matrícula inteira maior que zero | UC01 | Colaborador | CT013, CT030 | OK |
| RN012 | Equipe | Quantidade inteira | UC01, UC05 | ColaboradorProducao | CT031 | OK |
| RNF001 | Cliente | Interface simples pelo menu | - | Interface do sistema (Menu) | CT029 | OK |
| RNF002 | Cliente | Validação das entradas | UC01, UC05 | Colaborador | CT013 | OK |
| RNF003 | Cliente | Dados salvos no banco | - | ColaboradorRepositorio | CT027 | OK |
| RNF004 | Cliente | Novo tipo sem alterar os cálculos | UC03 | Colaborador | CT028 | OK |

## 4. Resultado dos testes

| Nível | Como foi feito | Resultado |
|---|---|---|
| Unitário | JUnit 5, sem banco | 57 testes aprovados |
| Integração | JUnit 5 com SQLite em arquivo temporário | 29 testes aprovados |
| Sistema | JUnit 5 simulando o menu, e execução manual do `.jar` | 24 testes aprovados e 13 casos conferidos à mão com print |
| Aceitação | Cenários dos casos de teste com resultado esperado, executados pelo menu | 32 de 32 casos aprovados |

Os detalhes de cada caso (cenário, resultado esperado, resultado obtido e evidência) estão em `04_Testes/Execucao_Casos_de_Teste.md`.

## 5. Métricas

Ver `10_Qualidade/Metricas_e_Indicadores.md`. Em resumo, a cobertura ficou em 92,2% das linhas e 90,4% dos ramos, e a densidade de defeitos em 7,5 defeitos/KLOC. As classes de regra de negócio e de cálculo (`modelo` e `servico`) ficaram com 100% das linhas cobertas.

## 6. Evidências

| Evidência | Onde está |
|---|---|
| Relatórios do JUnit | `04_Testes/Relatorios_Execucao/testes` |
| Relatório de cobertura do JaCoCo | `04_Testes/Relatorios_Execucao/cobertura/index.html` |
| Prints da execução pelo menu | `04_Testes/Evidencias` |
| Execução automática a cada envio | Aba Actions do repositório (fluxo `CI`) |
| Registro de defeitos | `10_Qualidade/Registro_de_Defeitos.md` |
| Revisão técnica | `10_Qualidade/Relatorio_de_Revisao_Tecnica.md` |

## 7. Conclusões

O sistema atende a todos os requisitos do cliente e às regras definidas pela equipe na A1. Os três tipos de colaborador são cadastrados com validação, o salário é calculado automaticamente, a folha geral, a folha individual e o resumo por tipo são gerados e os dados ficam salvos no SQLite entre uma execução e outra.

Os seis defeitos encontrados vieram da revisão do código contra a ERS e foram corrigidos antes da execução final. A maior parte era de validação (matrícula, quantidade e percentual), ligada às regras criadas pela equipe na A1 (RN009 a RN012). A avaliação mostrou o outro lado disso: o teto de 100% na comissão (RN009) não tinha base no pedido do cliente e foi retirado. Regra criada pela equipe precisa ser confirmada com o cliente antes de virar validação no código. Por isso a RN010, a RN011 e a RN012 ficam registradas como pendentes de validação com o cliente.

Ficam como pontos de melhoria para uma próxima versão:

- validar com o cliente a RN010, a RN011 e a RN012;
- trocar `double` por `BigDecimal` nos valores em dinheiro;
- usar branches e pull requests revisados, como o PGQ prevê. Na entrega da A3 os commits foram feitos direto na `main`; as correções de 03/12/2026 já foram feitas em branch e enviadas por pull request.

Com isso, a equipe considera o sistema pronto para homologação. Ver o Termo de Homologação em `09_Homologacao`.
