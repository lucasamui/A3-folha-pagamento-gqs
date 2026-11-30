# Relatório Final de Qualidade

| Item | Informação |
|---|---|
| Projeto | Sistema de Folha de Pagamento |
| Equipe | Lucas Veras Amui e Peterson Luis Taborda Garcia |
| Data | 30/11/2026 |
| Versão avaliada | Branch `main` no GitHub, executável `07_Executavel/folha-pagamento.jar` |

## 1. Resumo

| Indicador | Resultado |
|---|---|
| Cobertura | 86,7% das linhas (meta do PGQ: 80%) |
| Defeitos | 6 encontrados, 6 corrigidos, nenhum em aberto e nenhum crítico |
| Casos Aprovados | 31 de 31 (100%) |
| Testes automatizados | 95 de 95 aprovados |
| Requisitos atendidos | 26 de 26 (100%) |

As três metas do PGQ foram atingidas: cobertura acima de 80%, nenhum defeito crítico e todos os requisitos atendidos.

## 2. Situação dos requisitos (Matriz de Rastreabilidade atualizada)

| Requisito | Descrição resumida | Caso de Uso | Classe | Caso de Teste | Status |
|---|---|---|---|---|---|
| RF001 | Cadastro de colaborador | UC01 | Colaborador | CT001, CT002, CT003 | OK |
| RF002 | Cadastro do Padrão | UC01 | ColaboradorPadrao | CT001 | OK |
| RF003 | Cadastro do Comissionado | UC01 | ColaboradorComissionado | CT002 | OK |
| RF004 | Cadastro do Produção | UC01 | ColaboradorProducao | CT003 | OK |
| RF005 | Consulta de colaboradores | UC02 | ColaboradorRepositorio | CT020 | OK |
| RF006 | Cálculo do salário | UC03 | ColaboradorPadrao, ColaboradorComissionado, ColaboradorProducao | CT014, CT015, CT016, CT017 | OK |
| RF007 | Geração da folha | UC03 | FolhaPagamento | CT023, CT024 | OK |
| RF008 | Total da folha | UC04 | FolhaPagamento | CT025 | OK |
| RF009 | Inclusão, alteração, exclusão e consulta | UC01, UC02, UC05, UC06 | ColaboradorRepositorio | CT001, CT020, CT021, CT022 | OK |
| RF010 | Resumo por tipo | UC04 | FolhaPagamento | CT026 | OK |
| RN001 | Matrícula única | UC01 | ColaboradorRepositorio | CT004 | OK |
| RN002 | Nome obrigatório | UC01, UC05 | Colaborador | CT005, CT006 | OK |
| RN003 | Salário base não negativo | UC01, UC05 | Colaborador | CT007 | OK |
| RN004 | Vendas não negativas | UC01, UC05 | ColaboradorComissionado | CT008 | OK |
| RN005 | Percentual não negativo | UC01, UC05 | ColaboradorComissionado | CT009 | OK |
| RN006 | Quantidade não negativa | UC01, UC05 | ColaboradorProducao | CT011 | OK |
| RN007 | Valor por unidade não negativo | UC01, UC05 | ColaboradorProducao | CT012 | OK |
| RN008 | Salário final calculado pelo sistema | UC03 | Colaborador | CT019 | OK |
| RN009 | Percentual de 0 a 100 | UC01, UC05 | ColaboradorComissionado | CT010, CT015 | OK |
| RN010 | Arredondamento em duas casas | UC03, UC04 | Colaborador | CT018 | OK |
| RN011 | Matrícula inteira maior que zero | UC01 | Colaborador | CT013, CT030 | OK |
| RN012 | Quantidade inteira | UC01, UC05 | ColaboradorProducao | CT031 | OK |
| RNF001 | Interface simples pelo menu | - | Interface do sistema (Menu) | CT029 | OK |
| RNF002 | Validação das entradas | UC01, UC05 | Colaborador | CT013 | OK |
| RNF003 | Dados salvos no banco | - | ColaboradorRepositorio | CT027 | OK |
| RNF004 | Novo tipo sem alterar os cálculos | UC03 | Colaborador | CT028 | OK |

## 3. Resultado dos testes

| Nível | Como foi feito | Resultado |
|---|---|---|
| Unitário | JUnit 5, sem banco | 52 testes aprovados |
| Integração | JUnit 5 com SQLite em arquivo temporário | 21 testes aprovados |
| Sistema | JUnit 5 simulando o menu, e execução manual do `.jar` | 22 testes aprovados e 12 casos conferidos à mão com print |
| Aceitação | Cenários dos casos de teste com resultado esperado, executados pelo menu | 31 de 31 casos aprovados |

Os detalhes de cada caso (cenário, resultado esperado, resultado obtido e evidência) estão em `04_Testes/Execucao_Casos_de_Teste.md`.

## 4. Métricas

Ver `10_Qualidade/Metricas_e_Indicadores.md`. Em resumo, a cobertura ficou em 86,7% das linhas e 89,0% dos ramos. As classes de regra de negócio e de cálculo (`modelo` e `servico`) ficaram com 100% das linhas cobertas.

## 5. Evidências

| Evidência | Onde está |
|---|---|
| Relatórios do JUnit | `04_Testes/Relatorios_Execucao/testes` |
| Relatório de cobertura do JaCoCo | `04_Testes/Relatorios_Execucao/cobertura/index.html` |
| Prints da execução pelo menu | `04_Testes/Evidencias` |
| Execução automática a cada envio | Aba Actions do repositório (fluxo `CI`) |
| Registro de defeitos | `10_Qualidade/Registro_de_Defeitos.md` |
| Revisão técnica | `10_Qualidade/Relatorio_de_Revisao_Tecnica.md` |

## 6. Conclusões

O sistema atende a todos os requisitos levantados na A1. Os três tipos de colaborador são cadastrados com validação, o salário é calculado automaticamente, a folha e o resumo por tipo são gerados e os dados ficam salvos no SQLite entre uma execução e outra.

Os seis defeitos encontrados vieram da revisão do código contra a ERS e foram corrigidos antes da execução final. A maior parte era de validação (matrícula, quantidade e percentual), o que mostra que as regras criadas pela equipe na A1 (RN009 a RN012) fizeram diferença: sem elas, esses erros teriam passado.

Ficam como pontos de melhoria para uma próxima versão:

- aumentar a cobertura do pacote `repositorio` (76,4%), testando falhas de acesso ao banco;
- usar branches e pull requests revisados, como o PGQ prevê. Nesta entrega, os commits seguiram o padrão de mensagens, mas foram feitos direto na `main`.

Com isso, a equipe considera o sistema pronto para homologação. Ver o Termo de Homologação em `09_Homologacao`.
