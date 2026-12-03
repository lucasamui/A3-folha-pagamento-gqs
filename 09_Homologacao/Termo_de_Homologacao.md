# Termo de Homologação

| Item | Informação |
|---|---|
| Projeto | Sistema de Folha de Pagamento |
| Equipe | Lucas Veras Amui e Peterson Luis Taborda Garcia |
| Versão homologada | Branch `main` no GitHub, executável `07_Executavel/folha-pagamento.jar` |
| Data | 30/11/2026 |

## Declaração

Declaramos que o Sistema de Folha de Pagamento foi testado e atende aos requisitos definidos na Especificação de Requisitos de Software (ERS) da A1, a partir do documento de requisitos do cliente.

A homologação se baseia no seguinte:

- os 26 requisitos da ERS (RF001 a RF010, RN001 a RN012 e RNF001 a RNF004) estão com status OK na matriz de rastreabilidade;
- os 31 casos de teste foram executados e aprovados, e os de nível Sistema têm prints como evidência;
- os 95 testes automatizados passaram, com 86,7% de cobertura, acima da meta de 80% do PGQ;
- os 6 defeitos registrados foram corrigidos, e não há defeito crítico em aberto.

Os detalhes estão no Relatório Final de Qualidade (`10_Qualidade/Relatorio_Final_de_Qualidade.md`).

## Atualização de 03/12/2026

Este termo foi assinado para a versão de 30/11/2026. Depois da avaliação da A3, a equipe fez correções e testou de novo a versão atual da `main`:

- o limite de 100% na comissão foi retirado, porque não vinha do cliente (RN009 revisada);
- foi incluída a folha individual por matrícula (opção 7 do menu, CT032);
- valores tão altos que estourariam o cálculo passaram a ser recusados;
- foram incluídos testes de falha de acesso ao banco.

Resultado da nova execução: 32 de 32 casos de teste aprovados e 110 testes automatizados passando, com 92,16% de cobertura das linhas. Não há defeito novo nem defeito crítico em aberto.

Dos 26 requisitos da ERS, 22 vieram do cliente e 4 são regras da equipe (RN009 a RN012). A RN010, a RN011 e a RN012 ainda precisam ser validadas com o cliente.

## Resultado

| | Situação |
|---|---|
| [x] | Homologado |
| [ ] | Homologado com Ressalvas |
| [ ] | Não Homologado |

## Assinaturas

| Nome | Papel | Assinatura | Data |
|---|---|---|---|
| Lucas Veras Amui | Equipe de desenvolvimento | | 30/11/2026 |
| Peterson Luis Taborda Garcia | Equipe de desenvolvimento | | 30/11/2026 |
| | Cliente | | |
