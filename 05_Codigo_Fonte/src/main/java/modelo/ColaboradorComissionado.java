package modelo;

/**
 * Colaborador que recebe salário base mais comissão sobre as vendas.
 */
public class ColaboradorComissionado extends Colaborador {

    /** Maior percentual de comissão aceito (RN009). */
    public static final double PERCENTUAL_MAXIMO = 100;

    private double valorVendas;
    private double percentualComissao;

    /**
     * Cria um colaborador comissionado (RN004, RN005, RN009).
     * @param matricula matrícula
     * @param nome nome
     * @param salarioBase salário base
     * @param valorVendas valor das vendas, não negativo
     * @param percentualComissao percentual de 0 a 100 (5 representa 5%)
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
    }

    /**
     * Calcula base + vendas x percentual / 100.
     * @return salário final
     */
    @Override
    public double calcularSalario() {
        double comissao = valorVendas * (percentualComissao / PERCENTUAL_MAXIMO);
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
        this.valorVendas = validarNaoNegativo(
                valorVendas, "Valor das vendas não pode ser negativo.");
    }

    /**
     * Retorna o percentual de comissão.
     * @return percentual de 0 a 100
     */
    public double getPercentualComissao() {
        return percentualComissao;
    }

    /**
     * Altera o percentual de comissão.
     * @param percentualComissao novo percentual de 0 a 100
     */
    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = validarPercentual(percentualComissao);
    }

    /** RN005 e RN009: percentual informado de 0 a 100 (5 representa 5%). */
    private static double validarPercentual(double percentual) {
        validarNaoNegativo(percentual, "Percentual de comissão inválido: não pode ser negativo.");
        if (percentual > PERCENTUAL_MAXIMO) {
            throw new IllegalArgumentException(
                    "Percentual de comissão inválido: não pode ser maior que "
                    + (int) PERCENTUAL_MAXIMO + ".");
        }
        return percentual;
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
