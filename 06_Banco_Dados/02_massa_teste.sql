-- Massa de dados padrão do Plano de Testes (exemplos da ERS).
-- Totais esperados: Padrão R$ 2.000,00 | Comissionado R$ 3.000,00 | Produção R$ 2.675,00 | folha R$ 7.675,00
INSERT INTO colaborador (matricula, nome, tipo, salario_base) VALUES (1, 'João Silva', 'PADRAO', 2000);
INSERT INTO colaborador (matricula, nome, tipo, salario_base, valor_vendas, percentual_comissao) VALUES (2, 'Maria Santos', 'COMISSIONADO', 2500, 10000, 5);
INSERT INTO colaborador (matricula, nome, tipo, salario_base, quantidade_produzida, valor_por_unidade) VALUES (3, 'Pedro Souza', 'PRODUCAO', 2000, 150, 4.5);
