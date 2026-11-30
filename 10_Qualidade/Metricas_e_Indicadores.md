# Métricas e Indicadores de Qualidade

| Item | Informação |
|---|---|
| Projeto | Sistema de Folha de Pagamento |
| Data da medição | 30/11/2026 |
| Fonte | Execução do GitHub Actions na branch `main` (JUnit 5 e JaCoCo) e execução manual pelo menu |

## 1. Metas do PGQ

| Métrica | Meta | Resultado | Situação |
|---|---|---|---|
| Cobertura de testes (linhas) | 80% | 86,7% (370 de 427 linhas) | Atingida |
| Defeitos críticos em aberto | 0 | 0 | Atingida |
| Requisitos atendidos | 100% | 100% (26 de 26) | Atingida |

## 2. Testes automatizados

| Classe de teste | Nível | Testes | Aprovados |
|---|---|---|---|
| ColaboradorTest | Unitário | 29 | 29 |
| CasosUnitariosTest | Unitário | 15 | 15 |
| FolhaPagamentoTest | Unitário | 8 | 8 |
| ColaboradorRepositorioTest | Integração | 12 | 12 |
| CasosIntegracaoTest | Integração | 5 | 5 |
| FolhaPagamentoIntegracaoTest | Integração | 4 | 4 |
| MenuTest | Sistema | 12 | 12 |
| CasosSistemaTest | Sistema | 10 | 10 |
| **Total** | | **95** | **95** |

Nenhum teste falhou, deu erro ou foi ignorado.

## 3. Cobertura por pacote

| Pacote | Linhas cobertas | Cobertura de linhas | Cobertura de ramos (if/else) |
|---|---|---|---|
| modelo | 69 de 69 | 100% | 93,8% |
| servico | 66 de 66 | 100% | 100% |
| ui | 138 de 165 | 83,6% | 82,1% |
| repositorio | 97 de 127 | 76,4% | 92,3% |
| **Total** | **370 de 427** | **86,7%** | **89,0%** |

As linhas que ficaram de fora são quase todas de tratamento de erro do banco (quando o arquivo do SQLite não abre, por exemplo) e a classe `Main`, que só cria o menu e chama `executar()`. As regras de negócio e os cálculos (`modelo` e `servico`) estão com 100% das linhas cobertas.

## 4. Casos de teste

| Indicador | Quantidade |
|---|---|
| Planejados | 31 |
| Executados | 31 |
| Aprovados | 31 |
| Reprovados | 0 |
| Bloqueados | 0 |

Os 30 casos com teste automatizado foram aprovados no Actions. Os casos de nível Sistema também foram executados à mão pelo menu, com prints em `04_Testes/Evidencias`. O CT019 é só manual e foi aprovado pelos prints dos cadastros.

## 5. Defeitos

| Indicador | Quantidade |
|---|---|
| Defeitos encontrados | 6 |
| Defeitos corrigidos | 6 |
| Defeitos em aberto | 0 |
| Críticos | 0 |
| Altos | 1 (BUG004, corrigido) |
| Médios | 3 (BUG001, BUG002 e BUG003, corrigidos) |
| Baixos | 2 (BUG005 e BUG006, corrigidos) |

Todos os defeitos foram encontrados na revisão do código contra a ERS e o PGQ, antes da execução dos testes. A execução final não encontrou defeito novo.

## 6. Requisitos

| Tipo | Total | Atendidos |
|---|---|---|
| Requisitos funcionais (RF001 a RF010) | 10 | 10 |
| Regras de negócio (RN001 a RN012) | 12 | 12 |
| Requisitos não funcionais (RNF001 a RNF004) | 4 | 4 |
| **Total** | **26** | **26** |

A situação de cada requisito está na matriz do Relatório Final de Qualidade.
