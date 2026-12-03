package servico;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import modelo.Colaborador;
import modelo.Moeda;
import repositorio.ColaboradorRepositorio;

/**
 * Folha de pagamento: busca os colaboradores no repositório e faz os cálculos (total geral, total
 * por tipo e quantidade). Os métodos estáticos fazem as mesmas contas sobre uma lista, sem banco.
 */
public class FolhaPagamento {

    private static final String[] TIPOS = {
        Colaborador.TIPO_PADRAO,
        Colaborador.TIPO_COMISSIONADO,
        Colaborador.TIPO_PRODUCAO
    };

    private static final String SEM_COLABORADORES = "Não há colaboradores cadastrados.";

    private final ColaboradorRepositorio repositorio;

    /**
     * Cria a folha.
     * @param repositorio repositório de onde vêm os colaboradores
     */
    public FolhaPagamento(ColaboradorRepositorio repositorio) {
        if (repositorio == null) {
            throw new IllegalArgumentException("O repositório é obrigatório.");
        }
        this.repositorio = repositorio;
    }

    /**
     * Busca todos os colaboradores para compor a folha (RF007).
     * @return colaboradores ordenados por matrícula
     */
    public List<Colaborador> gerarFolha() {
        return repositorio.listarTodos();
    }

    /**
     * Soma o salário final de todos os colaboradores cadastrados (RF008).
     * @return total da folha
     */
    public double calcularTotal() {
        return calcularTotal(gerarFolha());
    }

    /**
     * Soma o salário final por tipo de colaborador (RF010).
     * @return mapa tipo -> total, sempre com os três tipos
     */
    public Map<String, Double> calcularTotalPorTipo() {
        return calcularTotalPorTipo(gerarFolha());
    }

    /**
     * Conta os colaboradores cadastrados (RF010).
     * @return quantidade de colaboradores
     */
    public int contarColaboradores() {
        return gerarFolha().size();
    }

    /**
     * Monta o texto da folha detalhada com os colaboradores cadastrados.
     * @return texto pronto para exibir
     */
    public String formatarFolha() {
        return formatarFolha(gerarFolha());
    }

    /**
     * Monta a folha de um único colaborador, buscado pela matrícula.
     * @param matricula matrícula do colaborador
     * @return texto pronto para exibir, ou aviso se a matrícula não estiver cadastrada
     */
    public String formatarFolhaIndividual(int matricula) {
        Colaborador colaborador = repositorio.buscarPorMatricula(matricula);
        if (colaborador == null) {
            return "===== FOLHA INDIVIDUAL =====" + System.lineSeparator()
                    + "Nenhum colaborador cadastrado com a matrícula " + matricula + "."
                    + System.lineSeparator();
        }
        return formatarFolhaIndividual(colaborador);
    }

    /**
     * Monta o texto do resumo com os colaboradores cadastrados.
     * @return texto pronto para exibir
     */
    public String formatarResumo() {
        return formatarResumo(gerarFolha());
    }

    /**
     * Soma o salário final dos colaboradores da lista.
     * @param colaboradores lista de colaboradores
     * @return total
     */
    public static double calcularTotal(List<Colaborador> colaboradores) {
        double total = 0;
        for (Colaborador c : colaboradores) {
            total += c.calcularSalario();
        }
        return conferirLimite(total);
    }

    /**
     * Soma o salário final por tipo. Tipos novos entram no mapa sem alterar esta classe (RNF004).
     * @param colaboradores lista de colaboradores
     * @return mapa tipo -> total, com os três tipos conhecidos primeiro
     */
    public static Map<String, Double> calcularTotalPorTipo(List<Colaborador> colaboradores) {
        Map<String, Double> totais = new LinkedHashMap<>();
        for (String tipo : TIPOS) {
            totais.put(tipo, 0.0);
        }
        for (Colaborador c : colaboradores) {
            totais.put(c.getTipo(),
                    conferirLimite(totais.getOrDefault(c.getTipo(), 0.0) + c.calcularSalario()));
        }
        return Collections.unmodifiableMap(totais);
    }

    /** Recusa totais que passam do limite do cálculo (resultado infinito). */
    private static double conferirLimite(double total) {
        if (Double.isInfinite(total)) {
            throw new IllegalArgumentException(
                    "O total da folha passa do limite que o sistema consegue calcular.");
        }
        return total;
    }

    /**
     * Conta os colaboradores por tipo.
     * @param colaboradores lista de colaboradores
     * @return mapa tipo -> quantidade, com os três tipos conhecidos primeiro
     */
    public static Map<String, Integer> contarPorTipo(List<Colaborador> colaboradores) {
        Map<String, Integer> quantidades = new LinkedHashMap<>();
        for (String tipo : TIPOS) {
            quantidades.put(tipo, 0);
        }
        for (Colaborador c : colaboradores) {
            quantidades.put(c.getTipo(), quantidades.getOrDefault(c.getTipo(), 0) + 1);
        }
        return Collections.unmodifiableMap(quantidades);
    }

    /**
     * Monta o texto da folha detalhada: uma linha por colaborador e o total geral.
     * @param colaboradores lista de colaboradores
     * @return texto pronto para exibir
     */
    public static String formatarFolha(List<Colaborador> colaboradores) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== FOLHA DE PAGAMENTO =====").append(System.lineSeparator());

        if (colaboradores.isEmpty()) {
            sb.append(SEM_COLABORADORES).append(System.lineSeparator());
            return sb.toString();
        }

        sb.append(String.format("%-10s %-25s %-13s %15s %15s %15s%n",
                "Matrícula", "Nome", "Tipo", "Salário base", "Adicionais", "Salário final"));

        for (Colaborador c : colaboradores) {
            sb.append(String.format("%-10d %-25s %-13s %15s %15s %15s%n",
                    c.getMatricula(),
                    c.getNome(),
                    c.getTipo(),
                    Moeda.formatar(c.getSalarioBase()),
                    Moeda.formatar(c.getAdicional()),
                    Moeda.formatar(c.calcularSalario())));
        }

        sb.append("TOTAL GERAL: ").append(Moeda.formatar(calcularTotal(colaboradores)))
                .append(System.lineSeparator());
        return sb.toString();
    }

    /**
     * Monta a folha de um colaborador: matrícula, nome, tipo, salário base, adicionais e salário final.
     * @param colaborador colaborador
     * @return texto pronto para exibir
     */
    public static String formatarFolhaIndividual(Colaborador colaborador) {
        String fim = System.lineSeparator();
        return "===== FOLHA INDIVIDUAL =====" + fim
                + "Matrícula: " + colaborador.getMatricula() + fim
                + "Nome: " + colaborador.getNome() + fim
                + "Tipo: " + colaborador.getTipo() + fim
                + "Salário base: " + Moeda.formatar(colaborador.getSalarioBase()) + fim
                + "Adicionais: " + Moeda.formatar(colaborador.getAdicional()) + fim
                + "Salário final: " + Moeda.formatar(colaborador.calcularSalario()) + fim;
    }

    /**
     * Monta o texto do resumo: quantidade, total por tipo e total geral.
     * @param colaboradores lista de colaboradores
     * @return texto pronto para exibir
     */
    public static String formatarResumo(List<Colaborador> colaboradores) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== RESUMO DA FOLHA =====").append(System.lineSeparator());

        if (colaboradores.isEmpty()) {
            sb.append(SEM_COLABORADORES).append(System.lineSeparator());
            return sb.toString();
        }

        sb.append("Colaboradores: ").append(colaboradores.size()).append(System.lineSeparator());

        Map<String, Double> totais = calcularTotalPorTipo(colaboradores);
        Map<String, Integer> quantidades = contarPorTipo(colaboradores);
        for (String tipo : totais.keySet()) {
            sb.append(tipo).append(": ")
                    .append(quantidades.get(tipo)).append(" colaborador(es) - ")
                    .append(Moeda.formatar(totais.get(tipo)))
                    .append(System.lineSeparator());
        }

        sb.append("TOTAL GERAL: ").append(Moeda.formatar(calcularTotal(colaboradores)))
                .append(System.lineSeparator());
        return sb.toString();
    }
}
