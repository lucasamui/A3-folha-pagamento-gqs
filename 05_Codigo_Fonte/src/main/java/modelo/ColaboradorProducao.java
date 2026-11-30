package modelo;

/**
 * Colaborador que recebe salário base mais produtividade (quantidade x valor por unidade).
 */
public class ColaboradorProducao extends Colaborador {

    private int quantidadeProduzida;
    private double valorPorUnidade;

    /**
     * Cria um colaborador de produção (RN006, RN007, RN012).
     * @param matricula matrícula
     * @param nome nome
     * @param salarioBase salário base
     * @param quantidadeProduzida quantidade inteira, não negativa
     * @param valorPorUnidade valor pago por unidade, não negativo
     */
    public ColaboradorProducao(
            int matricula,
            String nome,
            double salarioBase,
            int quantidadeProduzida,
            double valorPorUnidade) {

        super(matricula, nome, salarioBase);

        this.quantidadeProduzida = validarQuantidade(quantidadeProduzida);
        this.valorPorUnidade = validarNaoNegativo(
                valorPorUnidade, "Valor por unidade não pode ser negativo.");
    }

    /**
     * Calcula base + quantidade x valor por unidade.
     * @return salário final
     */
    @Override
    public double calcularSalario() {
        double produtividade = quantidadeProduzida * valorPorUnidade;
        return getSalarioBase() + produtividade;
    }

    /**
     * Retorna a quantidade produzida.
     * @return quantidade
     */
    public int getQuantidadeProduzida() {
        return quantidadeProduzida;
    }

    /**
     * Altera a quantidade produzida.
     * @param quantidadeProduzida nova quantidade, inteira e não negativa
     */
    public void setQuantidadeProduzida(int quantidadeProduzida) {
        this.quantidadeProduzida = validarQuantidade(quantidadeProduzida);
    }

    /**
     * Retorna o valor pago por unidade.
     * @return valor por unidade
     */
    public double getValorPorUnidade() {
        return valorPorUnidade;
    }

    /**
     * Altera o valor pago por unidade.
     * @param valorPorUnidade novo valor, não negativo
     */
    public void setValorPorUnidade(double valorPorUnidade) {
        this.valorPorUnidade = validarNaoNegativo(
                valorPorUnidade, "Valor por unidade não pode ser negativo.");
    }

    private static int validarQuantidade(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException(
                    "Quantidade produzida não pode ser negativa.");
        }
        return quantidade;
    }

    @Override
    protected String getDetalhes() {
        return " | Quantidade: " + quantidadeProduzida
                + " | Valor por unidade: " + Moeda.formatar(valorPorUnidade);
    }

    /**
     * Retorna o tipo Produção.
     * @return "Produção"
     */
    @Override
    public String getTipo() {
        return TIPO_PRODUCAO;
    }
}
