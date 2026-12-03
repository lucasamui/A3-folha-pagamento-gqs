# Registro de Defeitos

Severidade e fluxo de status conforme o PGQ: **Novo → Em_Correcao → Corrigido → Homologado → Fechado**.
Um defeito só passa para *Homologado* depois que o caso de teste ligado a ele for executado e aprovado, e para *Fechado* quando a homologação for assinada.

Os seis defeitos foram corrigidos por Peterson Luis Taborda Garcia e conferidos por Lucas Veras Amui na revisão. Em 30/11/2026, os casos de teste ligados a eles foram executados e aprovados, e o Termo de Homologação foi emitido. Por isso todos estão como *Fechado*.

| ID | Descrição | Origem | Requisito / CT | Severidade | Prioridade | Status | Solução aplicada |
|---|---|---|---|---|---|---|---|
| BUG001 | A matrícula era guardada como texto e só era verificada contra vazio. O sistema aceitava valores como `12A`, `0` e `-5`. | Revisão do código contra a ERS | RN011 / CT013, CT030 | Média | Alta | Fechado | Matrícula passou a `int`, validada como maior que zero no construtor, e é chave primária no banco (`matricula INTEGER PRIMARY KEY CHECK (matricula > 0)`). O menu recusa letras e pede de novo. |
| BUG002 | A quantidade produzida aceitava número com casas decimais (`double`). | Revisão do código contra a ERS | RN012 / CT031 | Média | Alta | Fechado | Campo passou a `int`. O menu recusa `10,5` com mensagem e pede o valor de novo. |
| BUG003 | O percentual de comissão acima de 100 era aceito. | Revisão do código contra a ERS | RN009 / CT010 | Média | Alta | Fechado (restrição revertida em 03/12/2026) | Validação com a constante `PERCENTUAL_MAXIMO` (100) no construtor e no `set`. Depois da avaliação da A3 a restrição foi retirada: ver a seção abaixo. |
| BUG004 | A consulta não mostrava os dados do tipo (vendas e comissão, ou quantidade e valor por unidade). | Revisão da consulta contra os critérios da ERS | RF005 / CT002, CT003 | Alta | Alta | Fechado | `toString()` passou a incluir os dados do tipo por meio de `getDetalhes()`. |
| BUG005 | Mensagens de erro sem padrão: algumas com acento e outras sem. | Revisão de código (item 8 do checklist do PGQ) | RNF001 | Baixa | Baixa | Fechado | Mensagens padronizadas com acentuação correta. |
| BUG006 | Classes e métodos públicos sem Javadoc, contra o padrão da seção 2 do PGQ. | Revisão de código (item 2 do checklist do PGQ) | PGQ | Baixa | Baixa | Fechado | Javadoc incluído em todas as classes e métodos públicos. |

## BUG003: restrição revertida depois da avaliação

O limite de 100% na comissão não vinha do cliente. O levantamento (T1) só pede que o percentual não seja negativo (RN005). O teto foi uma decisão da equipe na A1 (RN009), e por isso o BUG003 foi aberto quando o código aceitou 150%.

Na avaliação da A3, o professor apontou que esse teto não tem base nos requisitos do cliente e que uma comissão acima de 100% pode existir (por exemplo, numa campanha de vendas). Em 03/12/2026 a equipe retirou o limite:

- `ColaboradorComissionado`: saiu a constante `PERCENTUAL_MAXIMO`; `validarPercentual` só recusa valor negativo.
- RN009 revisada: o percentual não tem limite máximo.
- CT010 passou de "recusar 150%" para "aceitar 150%".
- Teste de regressão: base R$ 1.000,00, vendas R$ 2.000,00 e comissão de 150% dão adicional de R$ 3.000,00 e salário final de R$ 4.000,00, conferido no cadastro (`ColaboradorTest`, `CasosUnitariosTest.ct010` e `MenuTest`), na gravação no banco (`ColaboradorRepositorioTest`) e na folha (`FolhaPagamentoIntegracaoTest`).

O BUG003 continua no registro como histórico e continua contando nos indicadores, porque foi encontrado e tratado no período medido. A lição fica registrada: regra criada pela equipe precisa ser validada com o cliente antes de virar validação no código.

## Defeitos encontrados na execução dos testes

A execução de 30/11/2026 (95 testes automatizados e 31 casos de teste, com os de nível Sistema também feitos à mão pelo menu) não encontrou nenhum defeito novo.

A reexecução de 03/12/2026, depois das correções da avaliação (110 testes automatizados e 32 casos de teste), também não encontrou defeito novo. A falta da folha individual, apontada na avaliação, foi tratada como requisito do cliente que não tinha sido implementado (ver o Relatório Final de Qualidade) e entrou com o CT032.

## Resumo (para o Relatório Final)

| Indicador | Valor |
|---|---|
| Defeitos encontrados | 6 |
| Defeitos corrigidos | 6 |
| Defeitos em aberto | 0 |
| Críticos em aberto (meta: 0) | 0 |
| Altos em aberto | 0 |
