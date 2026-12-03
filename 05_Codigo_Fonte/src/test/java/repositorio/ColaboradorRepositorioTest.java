package repositorio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import modelo.Colaborador;
import modelo.ColaboradorComissionado;
import modelo.ColaboradorPadrao;
import modelo.ColaboradorProducao;

/** Testes de integração do repositório com um banco SQLite de teste (folha_teste.db), separado do oficial. */
class ColaboradorRepositorioTest {

    private static final double DELTA = 0.001;

    @TempDir
    Path pasta;

    private String url() {
        return "jdbc:sqlite:" + pasta.resolve("folha_teste.db");
    }

    @Test
    void comissaoAcimaDe100EGravadaELidaDoBanco() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorComissionado(1, "Ana Lima", 1000, 2000, 150));
        }
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            ColaboradorComissionado ana = (ColaboradorComissionado) repo.buscarPorMatricula(1);
            assertEquals(150, ana.getPercentualComissao(), DELTA);
            assertEquals(4000, ana.calcularSalario(), DELTA);
        }
    }

    @Test
    void bancoNovoComecaVazio() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            assertTrue(repo.listarTodos().isEmpty());
        }
    }

    @Test
    void salvarEBuscarGuardaOsDadosDeCadaTipo() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));
            repo.salvar(new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5));
            repo.salvar(new ColaboradorProducao(3, "Pedro Souza", 2000, 150, 4.5));

            Colaborador joao = repo.buscarPorMatricula(1);
            assertTrue(joao instanceof ColaboradorPadrao);
            assertEquals("João Silva", joao.getNome());

            ColaboradorComissionado maria = (ColaboradorComissionado) repo.buscarPorMatricula(2);
            assertEquals(2500, maria.getSalarioBase(), DELTA);
            assertEquals(10000, maria.getValorVendas(), DELTA);
            assertEquals(5, maria.getPercentualComissao(), DELTA);

            ColaboradorProducao pedro = (ColaboradorProducao) repo.buscarPorMatricula(3);
            assertEquals(150, pedro.getQuantidadeProduzida());
            assertEquals(4.5, pedro.getValorPorUnidade(), DELTA);
        }
    }

    @Test
    void matriculaDuplicadaERejeitadaEBancoNaoMuda() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));
            IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                    () -> repo.salvar(new ColaboradorPadrao(1, "Outro Nome", 100)));
            assertTrue(e.getMessage().contains("já cadastrada"));
            assertEquals(1, repo.listarTodos().size());
            assertEquals("João Silva", repo.buscarPorMatricula(1).getNome());
        }
    }

    @Test
    void existeMatriculaInformaSeAMatriculaEstaCadastrada() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));
            assertTrue(repo.existeMatricula(1));
            assertFalse(repo.existeMatricula(2));
        }
    }

    @Test
    void alterarGravaNovosValoresDeCadaTipo() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5));
            repo.salvar(new ColaboradorProducao(3, "Pedro Souza", 2000, 150, 4.5));

            ColaboradorComissionado maria = (ColaboradorComissionado) repo.buscarPorMatricula(2);
            maria.setValorVendas(15000);
            repo.alterar(maria);

            ColaboradorProducao pedro = (ColaboradorProducao) repo.buscarPorMatricula(3);
            pedro.setQuantidadeProduzida(200);
            repo.alterar(pedro);

            assertEquals(3250, repo.buscarPorMatricula(2).calcularSalario(), DELTA);
            assertEquals(2900, repo.buscarPorMatricula(3).calcularSalario(), DELTA);
        }
    }

    @Test
    void alterarMatriculaInexistenteGeraErro() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            assertThrows(IllegalArgumentException.class,
                    () -> repo.alterar(new ColaboradorPadrao(99, "Fantasma", 100)));
        }
    }

    @Test
    void excluirRemoveSomenteOColaboradorIndicado() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));
            repo.salvar(new ColaboradorPadrao(2, "Ana Lima", 2000));

            repo.excluir(1);

            assertNull(repo.buscarPorMatricula(1));
            assertEquals(1, repo.listarTodos().size());
        }
    }

    @Test
    void excluirMatriculaInexistenteGeraErro() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            assertThrows(IllegalArgumentException.class, () -> repo.excluir(42));
        }
    }

    @Test
    void buscarMatriculaInexistenteRetornaNulo() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            assertNull(repo.buscarPorMatricula(42));
        }
    }

    @Test
    void listarTodosVemOrdenadoPorMatricula() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorPadrao(30, "C", 100));
            repo.salvar(new ColaboradorPadrao(10, "A", 100));
            repo.salvar(new ColaboradorPadrao(20, "B", 100));

            List<Colaborador> lista = repo.listarTodos();
            assertEquals(10, lista.get(0).getMatricula());
            assertEquals(20, lista.get(1).getMatricula());
            assertEquals(30, lista.get(2).getMatricula());
        }
    }

    /** Tipo que o banco ainda não conhece: precisa ser recusado com mensagem clara, sem gravar nada. */
    private static class ColaboradorNovoTipo extends Colaborador {

        ColaboradorNovoTipo(int matricula, String nome, double base) {
            super(matricula, nome, base);
        }

        @Override
        public double calcularSalario() {
            return getSalarioBase();
        }

        @Override
        public String getTipo() {
            return "NovoTipo";
        }
    }

    @Test
    void tipoQueOBancoAindaNaoConheceERecusado() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                    () -> repo.salvar(new ColaboradorNovoTipo(5, "Teste", 1000)));
            assertTrue(e.getMessage().contains("ainda não guarda"));
            assertTrue(repo.listarTodos().isEmpty());
        }
    }

    @Test
    void caminhoInvalidoGeraRepositorioException() {
        String urlInvalida = "jdbc:sqlite:" + pasta.resolve("nao_existe").resolve("x.db");
        assertThrows(RepositorioException.class, () -> new ColaboradorRepositorio(urlInvalida));
    }

    // ---------- falhas de acesso ao banco ----------

    /** Executa comandos direto no arquivo do banco, por fora do repositório. */
    private void executarDireto(String... comandos) throws SQLException {
        try (Connection c = DriverManager.getConnection(url());
                Statement st = c.createStatement()) {
            for (String sql : comandos) {
                st.execute(sql);
            }
        }
    }

    @Test
    void arquivoQueNaoEBancoGeraErroAoCriarATabela() throws Exception {
        Files.writeString(pasta.resolve("folha_teste.db"),
                "Este arquivo é um texto qualquer e não um banco de dados SQLite. ".repeat(10));
        RepositorioException e = assertThrows(RepositorioException.class,
                () -> new ColaboradorRepositorio(url()));
        assertTrue(e.getMessage().contains("criar a tabela"));
    }

    @Test
    void operacoesComBancoFechadoGeramRepositorioException() {
        ColaboradorRepositorio repo = new ColaboradorRepositorio(url());
        ColaboradorPadrao joao = new ColaboradorPadrao(1, "João Silva", 2000);
        repo.close();

        assertThrows(RepositorioException.class, () -> repo.salvar(joao));
        assertThrows(RepositorioException.class, () -> repo.alterar(joao));
        assertThrows(RepositorioException.class, () -> repo.excluir(1));
        assertThrows(RepositorioException.class, () -> repo.buscarPorMatricula(1));
        assertThrows(RepositorioException.class, () -> repo.listarTodos());
        assertThrows(RepositorioException.class, () -> repo.existeMatricula(1));
    }

    @Test
    void falhaAoGravarNoBancoViraRepositorioException() throws Exception {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));
            // simula um banco que recusa qualquer gravação
            executarDireto(
                    "CREATE TRIGGER bloqueia_insert BEFORE INSERT ON colaborador"
                    + " BEGIN SELECT RAISE(ABORT, 'gravação bloqueada'); END",
                    "CREATE TRIGGER bloqueia_update BEFORE UPDATE ON colaborador"
                    + " BEGIN SELECT RAISE(ABORT, 'gravação bloqueada'); END",
                    "CREATE TRIGGER bloqueia_delete BEFORE DELETE ON colaborador"
                    + " BEGIN SELECT RAISE(ABORT, 'gravação bloqueada'); END");

            RepositorioException e = assertThrows(RepositorioException.class,
                    () -> repo.salvar(new ColaboradorPadrao(2, "Ana Lima", 3000)));
            assertTrue(e.getMessage().contains("salvar"));
            assertThrows(RepositorioException.class,
                    () -> repo.alterar(new ColaboradorPadrao(1, "João Silva", 2200)));
            assertThrows(RepositorioException.class, () -> repo.excluir(1));
            assertEquals(2000, repo.buscarPorMatricula(1).getSalarioBase(), DELTA);
        }
    }

    @Test
    void tipoDesconhecidoNoBancoGeraRepositorioException() throws Exception {
        // tabela criada antes, sem a restrição de tipo, com um registro de tipo que o sistema não conhece
        executarDireto(
                "CREATE TABLE colaborador (matricula INTEGER PRIMARY KEY, nome TEXT, tipo TEXT,"
                + " salario_base REAL, valor_vendas REAL, percentual_comissao REAL,"
                + " quantidade_produzida INTEGER, valor_por_unidade REAL)",
                "INSERT INTO colaborador (matricula, nome, tipo, salario_base)"
                + " VALUES (1, 'Carlos Dias', 'HORISTA', 1000)");

        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            assertThrows(RepositorioException.class, () -> repo.listarTodos());
            assertThrows(RepositorioException.class, () -> repo.buscarPorMatricula(1));
        }
    }
}
