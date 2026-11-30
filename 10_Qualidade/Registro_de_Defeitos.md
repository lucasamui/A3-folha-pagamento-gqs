# Registro de Defeitos

Severidade e fluxo de status conforme o PGQ: **Novo → Em_Correcao → Corrigido → Homologado → Fechado**.
Um defeito só passa para *Homologado* depois que o caso de teste ligado a ele for executado e aprovado, e para *Fechado* quando a homologação for assinada.

Campos **Data**, **Responsável** e a passagem de *Corrigido* para *Homologado* devem ser preenchidos pela equipe depois da execução dos testes.

| ID | Descrição | Origem | Requisito / CT | Severidade | Prioridade | Status | Solução aplicada |
|---|---|---|---|---|---|---|---|
| BUG001 | A matrícula era guardada como texto e só era verificada contra vazio. O sistema aceitava valores como `12A`, `0` e `-5`. | Revisão do código contra a ERS | RN011 / CT013, CT030 | Média | Alta | Corrigido | Matrícula passou a `int`, validada como maior que zero no construtor, e é chave primária no banco (`matricula INTEGER PRIMARY KEY CHECK (matricula > 0)`). O menu recusa letras e pede de novo. |
| BUG002 | A quantidade produzida aceitava número com casas decimais (`double`). | Revisão do código contra a ERS | RN012 / CT031 | Média | Alta | Corrigido | Campo passou a `int`. O menu recusa `10,5` com mensagem e pede o valor de novo. |
| BUG003 | O percentual de comissão acima de 100 era aceito. | Revisão do código contra a ERS | RN009 / CT010 | Média | Alta | Corrigido | Validação com a constante `PERCENTUAL_MAXIMO` (100) no construtor e no `set`. |
| BUG004 | A consulta não mostrava os dados do tipo (vendas e comissão, ou quantidade e valor por unidade). | Revisão da consulta contra os critérios da ERS | RF005 / CT002, CT003 | Alta | Alta | Corrigido | `toString()` passou a incluir os dados do tipo por meio de `getDetalhes()`. |
| BUG005 | Mensagens de erro sem padrão: algumas com acento e outras sem. | Revisão de código (item 8 do checklist do PGQ) | RNF001 | Baixa | Baixa | Corrigido | Mensagens padronizadas com acentuação correta. |
| BUG006 | Classes e métodos públicos sem Javadoc, contra o padrão da seção 2 do PGQ. | Revisão de código (item 2 do checklist do PGQ) | PGQ | Baixa | Baixa | Corrigido | Javadoc incluído em todas as classes e métodos públicos. |

## Defeitos encontrados na execução dos testes

Os testes de unidade, integração e aceitação ainda precisam ser executados na máquina da equipe. Registre aqui cada falha encontrada, usando o próximo ID (BUG007, BUG008…), com a mesma estrutura da tabela acima.

| ID | Descrição | Origem | Requisito / CT | Severidade | Prioridade | Status | Solução aplicada |
|---|---|---|---|---|---|---|---|
| BUG007 | | | | | | Novo | |

## Resumo (para o Relatório Final)

| Indicador | Valor |
|---|---|
| Defeitos encontrados | 6 (até agora) |
| Defeitos corrigidos | 6 |
| Críticos em aberto (meta: 0) | 0 |
| Altos em aberto | 0 |
