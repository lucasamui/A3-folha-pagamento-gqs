# Execução dos Casos de Teste e Testes de Aceitação

Este documento acompanha os 31 casos de teste (CT001 a CT031). Para cada um há o cenário, o resultado esperado e o teste automatizado equivalente. As colunas **Resultado obtido** e **Situação** devem ser preenchidas depois da execução.

## Como executar

1. **Automático:** na pasta `05_Codigo_Fonte`, rode `mvn test`. O resultado de cada teste aparece com o nome do CT (por exemplo, "CT015 - Calcular salário do colaborador Comissionado") e os relatórios ficam em `target/surefire-reports`. A cobertura fica em `target/site/jacoco/index.html`.
2. **Manual (testes de aceitação):** execute o `.jar` (`java -jar folha-pagamento.jar`), siga os passos de cada caso de nível *Sistema* e tire **prints** como evidência.

Dica: o banco do sistema (`folha_pagamento.db`) mantém os dados entre as execuções. Apague o arquivo antes dos casos que pedem banco vazio (CT024) ou que cadastram a massa de dados.

## Observações para a execução manual

- O sistema pede primeiro o **tipo** do colaborador e depois matrícula, nome e salário base (nos passos dos CT a ordem é outra, mas os dados são os mesmos).
- A matrícula `001` é um número inteiro e aparece como `1`.
- No CT013, a letra `A` no menu mostra "Opção inválida"; nos campos numéricos aparece "Valor inválido. Digite um número…".
- No CT031, a mensagem é "Valor inválido. Digite um número inteiro."
- Nos CT009 e CT010, a mensagem começa com "Percentual de comissão inválido".
- No cadastro, a matrícula repetida é avisada logo depois de digitada (CT004 no sistema).

## Diferenças entre os documentos (para corrigir)

- O **Plano de Testes** classifica o CT031 como *Unitário*, mas o documento de **Casos de Teste** o classifica como *Sistema*. Aqui ele foi tratado como Sistema (digitação no menu).
- O **CT028** (nível *Revisão técnica*) não aparece na tabela de níveis do Plano de Testes.

## Casos de teste

| CT | Requisito | Nível | Cenário | Resultado esperado | Teste automatizado | Resultado obtido | Situação |
|---|---|---|---|---|---|---|---|
| CT001 | RF001, RF002, RF009 | Sistema | Cadastrar Padrão (matrícula 1, João Silva, base 2000) e consultar. | Cadastro confirmado; João Silva aparece como Padrão, base R$ 2.000,00. | CasosSistemaTest.ct001CadastrarPadrao | | |
| CT002 | RF001, RF003 | Sistema | Cadastrar Comissionado (2, Maria Santos, base 2500, vendas 10000, 5%) e consultar. | Pede vendas e percentual; confirma; Maria aparece com vendas R$ 10.000,00 e 5%. | CasosSistemaTest.ct002CadastrarComissionado | | |
| CT003 | RF001, RF004 | Sistema | Cadastrar Produção (3, Pedro Souza, base 2000, 150 un, R$ 4,50) e consultar. | Pede quantidade e valor por unidade; confirma; aparece com 150 unidades a R$ 4,50. | CasosSistemaTest.ct003CadastrarProducao | | |
| CT004 | RN001 | Integração | Salvar matrícula 1 (João Silva, 2000) e tentar salvar matrícula 1 (Ana Lima, 3000). | Segundo cadastro recusado (matrícula já cadastrada); banco só com João Silva. | CasosIntegracaoTest.ct004BloquearMatriculaRepetida | | |
| CT005 | RN002 | Unitário | Criar ColaboradorPadrao com nome vazio. | Criação recusada; erro de nome obrigatório. | CasosUnitariosTest.ct005RecusarNomeVazio | | |
| CT006 | RN002 | Unitário | Criar ColaboradorPadrao com nome só com espaços. | Criação recusada; erro de nome obrigatório. | CasosUnitariosTest.ct006RecusarNomeSoComEspacos | | |
| CT007 | RN003 | Unitário | Criar ColaboradorPadrao com base -100. | Criação recusada; erro de salário base negativo. | CasosUnitariosTest.ct007RecusarSalarioBaseNegativo | | |
| CT008 | RN004 | Unitário | Criar Comissionado com vendas -500. | Criação recusada; erro de vendas negativas. | CasosUnitariosTest.ct008RecusarVendasNegativas | | |
| CT009 | RN005 | Unitário | Criar Comissionado com percentual -5. | Criação recusada; erro de percentual inválido. | CasosUnitariosTest.ct009RecusarPercentualNegativo | | |
| CT010 | RN009 | Unitário | Criar Comissionado com percentual 150. | Criação recusada; erro de percentual inválido. | CasosUnitariosTest.ct010RecusarPercentualAcimaDe100 | | |
| CT011 | RN006 | Unitário | Criar Produção com quantidade -10. | Criação recusada; erro de quantidade negativa. | CasosUnitariosTest.ct011RecusarQuantidadeNegativa | | |
| CT012 | RN007 | Unitário | Criar Produção com valor por unidade -2. | Criação recusada; erro de valor por unidade negativo. | CasosUnitariosTest.ct012RecusarValorPorUnidadeNegativo | | |
| CT013 | RNF002, RN011 | Sistema | Digitar `A` no menu; `12A` na matrícula; `abc` no salário base (matrícula 4, Ana Lima). | Em cada campo, mensagem de valor inválido e pede de novo, sem fechar. | CasosSistemaTest.ct013DigitarLetrasEmCampoNumerico | | |
| CT014 | RF006 | Unitário | Calcular salário de Padrão com base 2000. | R$ 2.000,00. | CasosUnitariosTest.ct014CalcularSalarioPadrao | | |
| CT015 | RF006, RN009 | Unitário | Calcular Comissionado: base 2500, vendas 10000, 5%. | R$ 3.000,00. | CasosUnitariosTest.ct015CalcularSalarioComissionado | | |
| CT016 | RF006 | Unitário | Calcular Produção: base 2000, 150 un a R$ 4,50. | R$ 2.675,00. | CasosUnitariosTest.ct016CalcularSalarioProducao | | |
| CT017 | RF006 | Unitário | Calcular com vendas 0 e com quantidade 0. | R$ 2.500,00 e R$ 2.000,00. | CasosUnitariosTest.ct017CalcularSalarioComAdicionaisZerados | | |
| CT018 | RN010 | Unitário | Comissionado base 1000, vendas 1234,56, 3%; formatar o salário. | R$ 1.037,04. | CasosUnitariosTest.ct018ArredondarEmDuasCasas | | |
| CT019 | RN008 | Sistema | Passar pelo cadastro dos três tipos e pela alteração anotando os campos pedidos. | Nenhuma tela pede o salário final. | — (somente manual) | | |
| CT020 | RF005, RF009 | Integração | Salvar a massa padrão e chamar listarTodos(). | Os 3 colaboradores voltam com tipo, base e dados do tipo. | CasosIntegracaoTest.ct020ConsultarColaboradoresCadastrados | | |
| CT021 | RF009 | Integração | Salvar João (base 2000), mudar a base para 2200 e alterar(). | A busca devolve base R$ 2.200,00. | CasosIntegracaoTest.ct021AlterarColaborador | | |
| CT022 | RF009 | Integração | Salvar a massa, excluir(1), buscar(1) e listarTodos(). | Busca vazia; lista só com Maria Santos e Pedro Souza. | CasosIntegracaoTest.ct022ExcluirColaborador | | |
| CT023 | RF007 | Sistema | Cadastrar a massa e gerar a folha. | Uma linha por colaborador: João R$ 2.000,00, Maria R$ 3.000,00, Pedro R$ 2.675,00. | CasosSistemaTest.ct023GerarFolha | | |
| CT024 | RF007 | Sistema | Banco vazio; gerar a folha. | Mensagem "Não há colaboradores cadastrados.", sem erro e sem fechar. | CasosSistemaTest.ct024GerarFolhaSemColaboradores | | |
| CT025 | RF008 | Sistema | Cadastrar a massa, gerar a folha e conferir o total. | R$ 7.675,00. | CasosSistemaTest.ct025CalcularTotalDaFolha | | |
| CT026 | RF010 | Sistema | Cadastrar a massa e emitir o resumo. | 3 colaboradores, total R$ 7.675,00, Padrão R$ 2.000,00, Comissionado R$ 3.000,00, Produção R$ 2.675,00. | CasosSistemaTest.ct026EmitirResumoPorTipo | | |
| CT027 | RNF003 | Integração | Salvar a massa, fechar a conexão, abrir de novo e listarTodos(). | Os 3 colaboradores aparecem com os mesmos dados. | CasosIntegracaoTest.ct027ManterDadosDepoisDeFechar | | |
| CT028 | RNF004 | Revisão técnica | Criar a classe ColaboradorHorista, gerar a folha com ela e conferir no Git (`git status`/`git diff`) que nenhuma outra classe mudou. | Nova classe compila, entra na folha e nenhuma outra classe foi alterada. | CasosUnitariosTest.ct028IncluirNovoTipoSemAlterarCalculos (a conferência no Git é manual) | | |
| CT029 | RNF001 | Sistema | Cadastrar, consultar, alterar e excluir um colaborador; gerar folha e resumo, tudo pelo menu. | Todas as tarefas pelas opções numeradas, cada uma com mensagem de sucesso ou erro. | CasosSistemaTest.ct029UsarOSistemaPeloMenu | | |
| CT030 | RN011 | Unitário | Criar ColaboradorPadrao com matrícula 0 e com matrícula -5. | As duas criações são recusadas (matrícula inválida). | CasosUnitariosTest.ct030RecusarMatriculaZeroOuNegativa | | |
| CT031 | RN012 | Sistema | Cadastrar Produção (5, Carlos Dias, base 2000) e digitar 10,5 na quantidade. | Mensagem de que deve ser número inteiro e pede de novo, sem fechar. | CasosSistemaTest.ct031RecusarQuantidadeComCasasDecimais | | |

## Resumo (para o Relatório de Testes)

| Indicador | Quantidade |
|---|---|
| Planejados | 31 |
| Executados | |
| Aprovados | |
| Reprovados | |
