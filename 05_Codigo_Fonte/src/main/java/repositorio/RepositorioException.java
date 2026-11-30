package repositorio;

/** Erro de acesso ao banco de dados. */
public class RepositorioException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Cria a exceção.
     * @param mensagem mensagem para o usuário
     */
    public RepositorioException(String mensagem) {
        super(mensagem);
    }

    /**
     * Cria a exceção.
     * @param mensagem mensagem para o usuário
     * @param causa erro original
     */
    public RepositorioException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
