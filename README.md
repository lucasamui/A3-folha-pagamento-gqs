# Sistema de Folha de Pagamento

[![CI](https://github.com/lucasamui/A3-folha-pagamento-gqs/actions/workflows/ci.yml/badge.svg)](https://github.com/lucasamui/A3-folha-pagamento-gqs/actions/workflows/ci.yml)
![Java 17](https://img.shields.io/badge/Java-17-blue)
![Testes](https://img.shields.io/badge/testes-110%20passando-brightgreen)
![Cobertura](https://img.shields.io/badge/cobertura-92%2C16%25-brightgreen)

Sistema de folha de pagamento em Java, feito com foco em Garantia da Qualidade de Software: requisitos rastreados, testes automatizados em três níveis, cobertura medida com JaCoCo e integração contínua no GitHub Actions.

Trabalho Integrador da disciplina de Garantia da Qualidade de Software (A1 e A3).

O sistema cadastra os colaboradores de uma empresa e calcula automaticamente quanto cada um tem a receber. São três tipos de colaborador:

- Padrão: recebe só o salário base.
- Comissionado: salário base + valor das vendas × percentual ÷ 100.
- Produção: salário base + quantidade produzida × valor por unidade.

Depois do cálculo, o sistema gera a folha de pagamento com o valor de cada colaborador, a folha individual de um colaborador (pela matrícula) e um resumo com o total da folha.

![Folha de pagamento gerada pelo sistema](04_Testes/Evidencias/06_CT023_CT025_folha.png)

## Resultados

| Indicador | Resultado |
|---|---|
| Testes automatizados | 110 (57 unitários, 29 de integração e 24 de sistema), todos passando |
| Cobertura de linhas | 92,16% (meta: 80%) |
| Cobertura de ramos | 90,40% |
| Casos de teste executados | 32 de 32 aprovados |
| Defeitos | 6 encontrados na revisão, 6 corrigidos (densidade de 7,5 defeitos/KLOC) |
| Nota da A3 | 37 de 40 (9,25) |

## Tecnologias

Java 17, Maven, SQLite (JDBC), JUnit 5, JaCoCo e GitHub Actions.

## Equipe

- Lucas Veras Amui: documentação, execução dos testes, qualidade e homologação
- Peterson Luis Taborda Garcia: desenvolvimento e testes automatizados

## Como executar

Para só usar o sistema, basta ter o Java 17 ou mais novo. Dentro da pasta 07_Executavel:

    java -jar folha-pagamento.jar

Para compilar e rodar os testes, também é preciso ter o Maven. Dentro da pasta 05_Codigo_Fonte:

    mvn test                                  (roda os testes e gera a cobertura em target/site/jacoco/index.html)
    mvn package                               (gera target/folha-pagamento.jar)
    java -jar target/folha-pagamento.jar      (abre o menu no console)

O banco de dados (`folha_pagamento.db`) é criado na pasta onde o sistema é executado. A cada envio ao GitHub, o fluxo `.github/workflows/ci.yml` roda os testes e gera o `.jar` (aba Actions).

## Onde está cada coisa

- 01_Requisitos: Documento de Visão, ERS e Matriz de Rastreabilidade
- 02_Analise: diagrama e descrição dos casos de uso
- 03_Projeto: diagramas UML e Documento de Arquitetura
- 04_Testes: Plano de Testes, Casos de Teste, registro da execução, relatórios do JUnit e do JaCoCo e prints
- 05_Codigo_Fonte: projeto Maven em Java (código e testes)
- 06_Banco_Dados: scripts do banco
- 07_Executavel: versão executável
- 08_Manuais: Manual do Usuário e Manual Técnico
- 09_Homologacao: Termo de Homologação
- 10_Qualidade: Plano de Garantia da Qualidade, registro de defeitos, métricas, revisão técnica, relatório final e checklist final
- 11_Apresentacao: informação sobre a apresentação (feita em aula)

O Planejamento do Projeto (EAP, cronograma e responsáveis) está na raiz do repositório.

## Entregas

- A1 (20/10/2026): planejamento, modelagem e qualidade
- A3 (01/12/2026): implementação, testes e homologação
