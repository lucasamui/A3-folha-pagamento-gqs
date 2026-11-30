package modelo;

/**
 * Colaborador que recebe apenas o salário base.
 */
public class ColaboradorPadrao extends Colaborador {

    /**
     * Cria um colaborador padrão.
     * @param matricula matrícula
     * @param nome nome
     * @param salarioBase salário base
     */
    public ColaboradorPadrao(int matricula, String nome, double salarioBase) {
        super(matricula, nome, salarioBase);
    }

    /**
     * Retorna o salário base.
     * @return salário final
     */
    @Override
    public double calcularSalario() {
        return getSalarioBase();
    }

    /**
     * Retorna o tipo Padrão.
     * @return "Padrão"
     */
    @Override
    public String getTipo() {
        return TIPO_PADRAO;
    }
}
