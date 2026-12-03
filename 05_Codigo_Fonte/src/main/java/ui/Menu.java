package ui;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

import modelo.Colaborador;
import modelo.ColaboradorComissionado;
import modelo.ColaboradorPadrao;
import modelo.ColaboradorProducao;
import repositorio.ColaboradorRepositorio;
import repositorio.RepositorioException;
import servico.FolhaPagamento;

/**
 * Menu numerado de console (camada de interface). Nas operações de cadastro e consulta fala direto
 * com o repositório; a folha e o resumo passam pela FolhaPagamento. Entradas inválidas geram
 * mensagem e o sistema continua funcionando.
 */
public class Menu {

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private static final String OPCAO_CADASTRAR = "1";
    private static final String OPCAO_CONSULTAR = "2";
    private static final String OPCAO_ALTERAR = "3";
    private static final String OPCAO_EXCLUIR = "4";
    private static final String OPCAO_FOLHA = "5";
    private static final String OPCAO_RESUMO = "6";
    private static final String OPCAO_FOLHA_INDIVIDUAL = "7";
    private static final String OPCAO_SAIR = "0";

    private static final int TIPO_PADRAO = 1;
    private static final int TIPO_COMISSIONADO = 2;
    private static final int TIPO_PRODUCAO = 3;

    private static final String SEM_COLABORADORES = "Não há colaboradores cadastrados.";
    private static final String NAO_ENCONTRADO = "Colaborador não encontrado.";

    private final ColaboradorRepositorio repositorio;
    private final FolhaPagamento folha;
    private final Scanner entrada;
    private final PrintStream saida;

    /**
     * Cria o menu lendo as digitações em UTF-8.
     * @param repositorio repositório dos colaboradores
     * @param in origem das digitações
     * @param out destino das mensagens
     */
    public Menu(ColaboradorRepositorio repositorio, InputStream in, PrintStream out) {
        this(repositorio, in, out, StandardCharsets.UTF_8);
    }

    /**
     * Cria o menu lendo as digitações com o conjunto de caracteres informado.
     * @param repositorio repositório dos colaboradores
     * @param in origem das digitações
     * @param out destino das mensagens
     * @param charset conjunto de caracteres usado para ler as digitações (acentos)
     */
    public Menu(ColaboradorRepositorio repositorio, InputStream in, PrintStream out, Charset charset) {
        this.repositorio = repositorio;
        this.folha = new FolhaPagamento(repositorio);
        this.entrada = new Scanner(in, charset);
        this.saida = out;
    }

    /** Executa o menu até o usuário escolher sair ou a entrada acabar. */
    public void executar() {
        saida.println("===== SISTEMA DE FOLHA DE PAGAMENTO =====");
        try {
            boolean continuar = true;
            while (continuar) {
                mostrarMenu();
                String opcao = lerLinha("Opção: ");
                try {
                    switch (opcao) {
                        case OPCAO_CADASTRAR:
                            cadastrar();
                            break;
                        case OPCAO_CONSULTAR:
                            consultar();
                            break;
                        case OPCAO_ALTERAR:
                            alterar();
                            break;
                        case OPCAO_EXCLUIR:
                            excluir();
                            break;
                        case OPCAO_FOLHA:
                            saida.println(folha.formatarFolha());
                            break;
                        case OPCAO_RESUMO:
                            saida.println(folha.formatarResumo());
                            break;
                        case OPCAO_FOLHA_INDIVIDUAL:
                            folhaIndividual();
                            break;
                        case OPCAO_SAIR:
                            continuar = false;
                            break;
                        default:
                            saida.println("Opção inválida. Escolha um número do menu.");
                    }
                } catch (IllegalArgumentException | RepositorioException e) {
                    saida.println("Erro: " + e.getMessage());
                }
            }
            saida.println("Sistema encerrado.");
        } catch (NoSuchElementException e) {
            saida.println("Entrada encerrada. Sistema finalizado.");
        }
    }

    private void mostrarMenu() {
        saida.println();
        saida.println(OPCAO_CADASTRAR + " - Cadastrar colaborador");
        saida.println(OPCAO_CONSULTAR + " - Consultar colaboradores");
        saida.println(OPCAO_ALTERAR + " - Alterar colaborador");
        saida.println(OPCAO_EXCLUIR + " - Excluir colaborador");
        saida.println(OPCAO_FOLHA + " - Gerar folha de pagamento");
        saida.println(OPCAO_RESUMO + " - Emitir resumo da folha");
        saida.println(OPCAO_FOLHA_INDIVIDUAL + " - Emitir folha individual");
        saida.println(OPCAO_SAIR + " - Sair");
    }

    private void cadastrar() {
        saida.println("Tipos: " + TIPO_PADRAO + " - Padrão | " + TIPO_COMISSIONADO
                + " - Comissionado | " + TIPO_PRODUCAO + " - Produção");
        int tipo = lerInteiro("Tipo: ");
        if (tipo < TIPO_PADRAO || tipo > TIPO_PRODUCAO) {
            throw new IllegalArgumentException("Tipo inválido. Escolha 1, 2 ou 3.");
        }

        int matricula = lerInteiro("Matrícula: ");
        if (repositorio.existeMatricula(matricula)) {
            throw new IllegalArgumentException("Matrícula já cadastrada: " + matricula + ".");
        }

        String nome = lerLinha("Nome: ");
        double base = lerDecimal("Salário base: ");

        Colaborador colaborador;
        switch (tipo) {
            case TIPO_PADRAO:
                colaborador = new ColaboradorPadrao(matricula, nome, base);
                break;
            case TIPO_COMISSIONADO: {
                double vendas = lerDecimal("Valor das vendas: ");
                double percentual = lerDecimal("Percentual de comissão (%): ");
                colaborador = new ColaboradorComissionado(matricula, nome, base, vendas, percentual);
                break;
            }
            case TIPO_PRODUCAO: {
                int quantidade = lerInteiro("Quantidade produzida: ");
                double valorUnidade = lerDecimal("Valor por unidade: ");
                colaborador = new ColaboradorProducao(matricula, nome, base, quantidade, valorUnidade);
                break;
            }
            default:
                throw new IllegalArgumentException("Tipo inválido. Escolha 1, 2 ou 3.");
        }

        repositorio.salvar(colaborador);
        saida.println("Colaborador cadastrado com sucesso.");
    }

    private void consultar() {
        String texto = lerLinha("Matrícula (ENTER para listar todos): ");

        if (texto.isEmpty()) {
            List<Colaborador> todos = repositorio.listarTodos();
            if (todos.isEmpty()) {
                saida.println(SEM_COLABORADORES);
            }
            for (Colaborador c : todos) {
                saida.println(c);
            }
            return;
        }

        Integer matricula = converterInteiro(texto);
        if (matricula == null) {
            saida.println("Matrícula inválida.");
            return;
        }

        Colaborador encontrado = repositorio.buscarPorMatricula(matricula);
        if (encontrado == null) {
            saida.println(NAO_ENCONTRADO);
        } else {
            saida.println(encontrado);
        }
    }

    private void alterar() {
        int matricula = lerInteiro("Matrícula do colaborador: ");
        Colaborador c = repositorio.buscarPorMatricula(matricula);
        if (c == null) {
            saida.println(NAO_ENCONTRADO);
            return;
        }

        saida.println(c);
        saida.println("Pressione ENTER para manter o valor atual.");

        c.setSalarioBase(lerDecimalOpcional("Salário base", c.getSalarioBase()));

        if (c instanceof ColaboradorComissionado) {
            ColaboradorComissionado cc = (ColaboradorComissionado) c;
            cc.setValorVendas(lerDecimalOpcional("Valor das vendas", cc.getValorVendas()));
            cc.setPercentualComissao(lerDecimalOpcional(
                    "Percentual de comissão (%)", cc.getPercentualComissao()));
        } else if (c instanceof ColaboradorProducao) {
            ColaboradorProducao cp = (ColaboradorProducao) c;
            cp.setQuantidadeProduzida(lerInteiroOpcional(
                    "Quantidade produzida", cp.getQuantidadeProduzida()));
            cp.setValorPorUnidade(lerDecimalOpcional("Valor por unidade", cp.getValorPorUnidade()));
        }

        repositorio.alterar(c);
        saida.println("Colaborador alterado com sucesso.");
        saida.println(c);
    }

    private void excluir() {
        int matricula = lerInteiro("Matrícula do colaborador: ");
        if (!repositorio.existeMatricula(matricula)) {
            saida.println(NAO_ENCONTRADO);
            return;
        }
        repositorio.excluir(matricula);
        saida.println("Colaborador excluído com sucesso.");
    }

    private void folhaIndividual() {
        Integer matricula = converterInteiro(lerLinha("Matrícula do colaborador: "));
        if (matricula == null) {
            saida.println("Matrícula inválida.");
            return;
        }
        saida.println(folha.formatarFolhaIndividual(matricula));
    }

    // ---------- leitura de dados ----------

    private String lerLinha(String prompt) {
        saida.print(prompt);
        return entrada.nextLine().trim();
    }

    private int lerInteiro(String prompt) {
        while (true) {
            Integer valor = converterInteiro(lerLinha(prompt));
            if (valor != null) {
                return valor;
            }
            saida.println("Valor inválido. Digite um número inteiro.");
        }
    }

    private double lerDecimal(String prompt) {
        while (true) {
            Double valor = converterDecimal(lerLinha(prompt));
            if (valor != null) {
                return valor;
            }
            saida.println("Valor inválido. Digite um número (ex.: 2500,50).");
        }
    }

    private int lerInteiroOpcional(String rotulo, int atual) {
        while (true) {
            String texto = lerLinha(rotulo + " [" + atual + "]: ");
            if (texto.isEmpty()) {
                return atual;
            }
            Integer valor = converterInteiro(texto);
            if (valor != null) {
                return valor;
            }
            saida.println("Valor inválido. Digite um número inteiro.");
        }
    }

    private double lerDecimalOpcional(String rotulo, double atual) {
        while (true) {
            String texto = lerLinha(rotulo + " [" + String.format(PT_BR, "%.2f", atual) + "]: ");
            if (texto.isEmpty()) {
                return atual;
            }
            Double valor = converterDecimal(texto);
            if (valor != null) {
                return valor;
            }
            saida.println("Valor inválido. Digite um número (ex.: 2500,50).");
        }
    }

    private Integer converterInteiro(String texto) {
        if (!texto.matches("-?\\d+")) {
            return null;
        }
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** Aceita vírgula ou ponto como separador decimal, sem separador de milhar. */
    private Double converterDecimal(String texto) {
        if (!texto.matches("-?\\d+([.,]\\d+)?")) {
            return null;
        }
        return Double.parseDouble(texto.replace(',', '.'));
    }
}
