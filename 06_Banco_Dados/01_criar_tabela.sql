-- Banco: SQLite (arquivo folha_pagamento.db, criado na primeira execução do sistema).
-- Tabela única; a coluna "tipo" guarda PADRAO, COMISSIONADO ou PRODUCAO.
-- Colunas que não se aplicam ao tipo ficam vazias (NULL). O salário final não é gravado (RN008).
CREATE TABLE IF NOT EXISTS colaborador (
    matricula            INTEGER PRIMARY KEY CHECK (matricula > 0),
    nome                 TEXT    NOT NULL,
    tipo                 TEXT    NOT NULL CHECK (tipo IN ('PADRAO','COMISSIONADO','PRODUCAO')),
    salario_base         REAL    NOT NULL CHECK (salario_base >= 0),
    valor_vendas         REAL,
    percentual_comissao  REAL,
    quantidade_produzida INTEGER,
    valor_por_unidade    REAL
);
