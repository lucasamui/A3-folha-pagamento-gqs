package modelo;

/**
 * Colaborador que recebe salário base mais comissão sobre as vendas.
 */
public class ColaboradorComissionado extends Colaborador {

    /** Divisor do percentual: 5 representa 5% (RN005). */
    private static final double CEM = 100;

    private double valorVendas;
    private double percentualComissao;

    /**
     * Cria um colaborador comissionado (RN004, RN005, RN009).
     * @param matricula matrícula
     * @param nome nome
     * @param salarioBase salário base
     * @param valorVendas valor das vendas, não negativo
     * @param percentualComissao percentual não negativo (5 representa 5%)
     */
    public ColaboradorComissionado(
            int matricula,
            String nome,
            double salarioBase,
            double valorVendas,
            double percentualComissao) {

        super(matricula, nome, salarioBase);

        this.valorVendas = validarNaoNegativo(
                valorVendas, "Valor das vendas não pode ser negativo.");
        this.percentualComissao = validarPercentual(percentualComissao);
        validarSalarioFinal();
    }

    /**
     * Calcula base + vendas x percentual / 100.
     * @return salário final
     */
    @Override
    public double calcularSalario() {
        double comissao = valorVendas * (percentualComissao / CEM);
        return getSalarioBase() + comissao;
    }

    /**
     * Retorna o valor das vendas.
     * @return valor das vendas
     */
    public double getValorVendas() {
        return valorVendas;
    }

    /**
     * Altera o valor das vendas.
     * @param valorVendas novo valor, não negativo
     */
    public void setValorVendas(double valorVendas) {
        double anterior = this.valorVendas;
        this.valorVendas = validarNaoNegativo(
                valorVendas, "Valor das vendas não pode ser negativo.");
        try {
            validarSalarioFinal();
        } catch (IllegalArgumentException e) {
            this.valorVendas = anterior;
            throw e;
        }
    }

    /**
     * Retorna o percentual de comissão.
     * @return percentual (5 representa 5%)
     */
    public double getPercentualComissao() {
        return percentualComissao;
    }

    /**
     * Altera o percentual de comissão.
     * @param percentualComissao novo percentual, não negativo
     */
    public void setPercentualComissao(double percentualComissao) {
        double anterior = this.percentualComissao;
        this.percentualComissao = validarPercentual(percentualComissao);
        try {
            validarSalarioFinal();
        } catch (IllegalArgumentException e) {
            this.percentualComissao = anterior;
            throw e;
        }
    }

    /** RN005 e RN009: percentual não negativo, sem limite máximo (5 representa 5%). */
    private static double validarPercentual(double percentual) {
        return validarNaoNegativo(
                percentual, "Percentual de comissão inválido: não pode ser negativo.");
    }

    @Override
    protected String getDetalhes() {
        return " | Vendas: " + Moeda.formatar(valorVendas)
                + " | Comissão: " + Moeda.formatarPercentual(percentualComissao);
    }

    /**
     * Retorna o tipo Comissionado.
     * @return "Comissionado"
     */
    @Override
    public String getTipo() {
        return TIPO_COMISSIONADO;
    }
}
