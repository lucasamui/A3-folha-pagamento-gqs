# Relatório de Revisão Técnica

| Item | Informação |
|---|---|
| Projeto | Sistema de Folha de Pagamento |
| Data | 30/11/2026 |
| Participantes | Lucas Veras Amui e Peterson Luis Taborda Garcia |
| Base da revisão | Código-fonte da A3 conferido contra a ERS, o Documento de Arquitetura, os diagramas da A1, o Plano de Testes, os Casos de Teste e o PGQ |

## 1. Checklist de revisão de código (PGQ, seção 4)

| Nº | Item | Situação | Observação |
|---|---|---|---|
| 1 | O código compila e todos os testes passam. | Atendido | No GitHub Actions os 95 testes passaram, com 86,7% de cobertura. Relatórios em `04_Testes/Relatorios_Execucao`. Depois das correções de 03/12/2026, os 110 testes passaram, com 87,2% de cobertura. |
| 2 | Segue o padrão de nomes e formatação da seção 2. | Atendido | Javadoc em todas as classes e métodos públicos, números fixos em constantes, atributos `private`, 4 espaços. |
| 3 | Todas as entradas são validadas (RN002 a RN007, RN009, RN011 e RN012). | Atendido | Testes CT005 a CT012, CT030 e CT031. Desde 03/12/2026 a RN009 não limita mais o percentual (CT010 passou a aceitar 150%). |
| 4 | O programa não trava quando recebe um valor inválido. | Atendido | CT013 e CT031 executados pelo menu, com prints em `04_Testes/Evidencias`. |
| 5 | Os cálculos batem com as fórmulas da ERS. | Atendido | Testes CT014 a CT018. |
| 6 | Toda alteração nova tem teste. | Atendido | Testes por classe e por caso de teste (CT001 a CT032). |
| 7 | Não tem código repetido nem código comentado sem uso. | Atendido | Sem código comentado. As leituras do menu têm uma pequena repetição entre as versões obrigatória e opcional. |
| 8 | As mensagens mostradas ao usuário estão corretas e sem erro de digitação. | Atendido | Mensagens padronizadas e acentuadas, conferidas nos prints. |

## 2. Não conformidades e problemas encontrados

| Nº | Onde | Problema | Correção / ação |
|---|---|---|---|
| NC01 | Código inicial | Matrícula como texto, aceitando `12A`, `0` e `-5` (RN011). | Corrigido (BUG001). |
| NC02 | Código inicial | Quantidade produzida aceitando casas decimais (RN012). | Corrigido (BUG002). |
| NC03 | Código inicial | Percentual acima de 100 aceito (RN009). | Corrigido (BUG003). Em 03/12/2026, depois da avaliação, a restrição foi revertida: o teto de 100% era decisão da equipe e não do cliente (ver NC14). |
| NC04 | Código inicial | Mensagens de erro com e sem acento. | Corrigido (BUG005). |
| NC05 | Código inicial | Sem Javadoc, contra o PGQ, seção 2. | Corrigido (BUG006). |
| NC06 | Documento de Arquitetura, seção 3 | O pacote da interface se chama `interface`, palavra reservada do Java. | Documento atualizado: pacote `ui`, com as classes Main e Menu. |
| NC07 | Plano de Testes x Casos de Teste | O CT031 é *Unitário* no Plano e *Sistema* nos Casos de Teste. | Plano atualizado: CT031 no nível Sistema. |
| NC08 | Plano de Testes | O CT028 (revisão técnica) não aparece na tabela de níveis. | Plano atualizado: linha Revisão técnica com o CT028. |
| NC09 | Repositório | O README diz que o Planejamento do Projeto (EAP, cronograma e responsáveis) está na raiz, mas o arquivo não está no repositório. | Incluído `Planejamento do Projeto.pdf` na raiz. |
| NC10 | Repositório | O README ensinava a executar com `javac *.java`. | README atualizado para Maven. |
| NC11 | ERS | Matriz de rastreabilidade com todos os status em "Pendente". | Status atualizados para OK depois da execução dos testes. |
| NC12 | Análise | O diagrama de casos de uso não tinha a tabela do Anexo I. | Criado `02_Analise/Casos_de_Uso.md`. |
| NC13 | Processo (PGQ, seção 3) | O PGQ exige branches, pull requests revisados e commits no padrão `feat:`, `fix:`, `test:`. A `main` tem 1 commit. | A A3 foi enviada em commits no padrão (`feat:`, `ci:`, `docs:`, `test:`, `build:`), mas direto na `main`, sem branch e pull request. Fica como melhoria para as próximas versões. |
| NC14 | Avaliação da A3 (30/11/2026) | O teto de 100% na comissão (RN009) não vem do cliente e impedia comissões maiores. | Restrição retirada em 03/12/2026; RN009, CT010 e BUG003 revisados e teste de regressão com 150% incluído. |
| NC15 | Avaliação da A3 (30/11/2026) | O cliente pede folha individual e consolidada (escopo e critérios de aceitação do T1), mas só a consolidada existia. | Incluída a opção 7 (folha individual por matrícula) e o CT032. |
| NC16 | Avaliação da A3 (30/11/2026) | As Métricas não mostravam a densidade de defeitos, e o "26 de 26 requisitos" misturava requisitos do cliente com decisões da equipe. | Densidade incluída nas Métricas (fórmula, tamanho, período e escopo) e matriz do Relatório Final separada por origem. |
| NC17 | Avaliação da A3 (30/11/2026), recomendações | Sem proteção contra estouro numérico com valores muito altos, e sem testes de falha de acesso ao banco. | Valores que estourariam o cálculo agora são recusados (validação no modelo e no total da folha), e foram incluídos quatro testes de falha do banco. |

## 3. Correções realizadas

As não conformidades NC01 a NC12 foram corrigidas. A NC13 fica registrada como melhoria para as próximas versões.

## 4. Lições aprendidas

- Conferir o código contra a ERS logo no início teria evitado as falhas de validação (matrícula, quantidade e percentual).
- Documentos e código precisam ser revisados juntos: o nome de pacote reservado só apareceu na hora de implementar.
- Manter a matriz de rastreabilidade atualizada a cada teste evita deixar tudo para o fim.
- Rodar os testes automaticamente a cada envio (GitHub Actions) mostra problemas mais cedo.
