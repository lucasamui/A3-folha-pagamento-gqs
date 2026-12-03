# Casos de Uso

Complementa o `Diagrama casos de Uso.png` com a tabela do Anexo I (seção 3). Ator de todos os casos: **Administrador**.

| Código | Nome | Ator | Objetivo | Requisitos |
|---|---|---|---|---|
| UC01 | Cadastrar Colaborador | Administrador | Cadastrar um colaborador Padrão, Comissionado ou Produção, informando matrícula, nome, salário base e os dados do tipo. | RF001 a RF004, RF009, RN001 a RN007, RN009, RN011, RN012 |
| UC02 | Consultar Colaboradores | Administrador | Ver os colaboradores cadastrados, todos ou um por matrícula, com os dados cadastrais e de remuneração. | RF005, RF009 |
| UC03 | Gerar Folha | Administrador | Gerar a folha com matrícula, nome, tipo, salário base, adicionais e salário final de cada colaborador. Também pode ser emitida a folha de um colaborador só, pela matrícula (folha individual). | RF006, RF007, RN008, RN010 |
| UC04 | Emitir Resumo | Administrador | Emitir o resumo com a quantidade de colaboradores, o total da folha e o total por tipo. | RF008, RF010, RN010 |
| UC05 | Alterar Colaborador | Administrador | Alterar o salário base e os dados do tipo de um colaborador já cadastrado. | RF009, RN002 a RN007, RN009, RN012 |
| UC06 | Excluir Colaborador | Administrador | Excluir um colaborador, que deixa de aparecer na consulta e na folha. | RF009 |
