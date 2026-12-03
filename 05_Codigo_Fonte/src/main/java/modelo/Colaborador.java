package modelo;

/**
 * Colaborador da folha de pagamento. Cada tipo de remuneração é uma subclasse
 * que define como o salário final é calculado.
 */
public abstract class Colaborador {

    /** Nome do tipo Padrão, como aparece nas telas e relatórios. */
    public static final String TIPO_PADRAO = "Padrão";
    /** Nome do tipo Comissionado, como aparece nas telas e relatórios. */
    public static final String TIPO_COMISSIONADO = "Comissionado";
    /** Nome do tipo Produção, como aparece nas telas e relatórios. */
    public static final String TIPO_PRODUCAO = "Produção";

    /** Mensagem para valores tão altos que o salário final não pode ser calculado. */
    protected static final String MENSAGEM_VALOR_ALTO =
            "Valores muito altos: o salário final passa do limite que o sistema consegue calcular.";

    private final int matricula;
    private final String nome;
    private double salarioBase;

    /**
     * Cria um colaborador validando matrícula, nome e salário base (RN002, RN003, RN011).
     * @param matricula número inteiro maior que zero
     * @param nome nome obrigatório
     * @param salarioBase salário base, não negativo
     * @throws IllegalArgumentException se algum dado for inválido
     */
    public Colaborador(int matricula, String nome, double salarioBase) {

        if (matricula <= 0) {
            throw new IllegalArgumentException(
                    "Matrícula inválida: deve ser um número inteiro maior que zero.");
        }

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nome é obrigatório.");
        }

        this.matricula = matricula;
        this.nome = nome.trim();
        this.salarioBase = validarNaoNegativo(
                salarioBase, "Salário base não pode ser negativo.");
    }

    /**
     * Calcula o salário final de acordo com o tipo do colaborador.
     * @return salário final em reais
     */
    public abstract double calcularSalario();

    /**
     * Informa o tipo do colaborador.
     * @return nome do tipo (Padrão, Comissionado ou Produção)
     */
    public abstract String getTipo();

    /** Valor que o colaborador recebe além do salário base (comissão ou produtividade). */
    public double getAdicional() {
        return calcularSalario() - salarioBase;
    }

    /**
     * Retorna a matrícula.
     * @return matrícula
     */
    public int getMatricula() {
        return matricula;
    }

    /**
     * Retorna o nome.
     * @return nome sem espaços nas pontas
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna o salário base.
     * @return salário base
     */
    public double getSalarioBase() {
        return salarioBase;
    }

    /**
     * Altera o salário base.
     * @param salarioBase novo valor, não negativo
     * @throws IllegalArgumentException se o valor for inválido
     */
    public void setSalarioBase(double salarioBase) {
        double anterior = this.salarioBase;
        this.salarioBase = validarNaoNegativo(
                salarioBase, "Salário base não pode ser negativo.");
        try {
            validarSalarioFinal();
        } catch (IllegalArgumentException e) {
            this.salarioBase = anterior;
            throw e;
        }
    }

    /**
     * Confere se o salário final cabe no cálculo. Valores muito altos (ex.: comissão de 1e300%)
     * dariam um resultado infinito; nesse caso o valor é recusado.
     * @throws IllegalArgumentException se o salário final passar do limite
     */
    protected void validarSalarioFinal() {
        if (Double.isInfinite(calcularSalario())) {
            throw new IllegalArgumentException(MENSAGEM_VALOR_ALTO);
        }
    }

    /** Rejeita valores negativos, NaN e infinitos. */
    protected static double validarNaoNegativo(double valor, String mensagem) {
        if (Double.isNaN(valor) || Double.isInfinite(valor) || valor < 0) {
            throw new IllegalArgumentException(mensagem);
        }
        return valor;
    }

    /**
     * Resume os dados do colaborador em uma linha.
     * @return texto com matrícula, nome, tipo, valores e salário final
     */
    @Override
    public String toString() {
        return "Matrícula: " + matricula
                + " | Nome: " + nome
                + " | Tipo: " + getTipo()
                + " | Salário Base: " + Moeda.formatar(salarioBase)
                + getDetalhes()
                + " | Salário Final: " + Moeda.formatar(calcularSalario());
    }

    /** Dados específicos do tipo, já com o separador " | " na frente (vazio para o tipo Padrão). */
    protected String getDetalhes() {
        return "";
    }
}
