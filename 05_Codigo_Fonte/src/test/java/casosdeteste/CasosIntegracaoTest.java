package casosdeteste;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import modelo.Colaborador;
import modelo.ColaboradorComissionado;
import modelo.ColaboradorPadrao;
import modelo.ColaboradorProducao;
import repositorio.ColaboradorRepositorio;

/** Casos de teste de nível integração (CT004, CT020, CT021, CT022 e CT027), com banco de teste separado. */
class CasosIntegracaoTest {

    private static final double DELTA = 0.001;

    @TempDir
    Path pasta;

    private String url() {
        return "jdbc:sqlite:" + pasta.resolve("folha_teste.db");
    }

    private static void salvarMassaPadrao(ColaboradorRepositorio repo) {
        repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));
        repo.salvar(new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5));
        repo.salvar(new ColaboradorProducao(3, "Pedro Souza", 2000, 150, 4.5));
    }

    @Test
    @DisplayName("CT004 - Bloquear matrícula repetida")
    void ct004BloquearMatriculaRepetida() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));

            IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                    () -> repo.salvar(new ColaboradorPadrao(1, "Ana Lima", 3000)));

            assertTrue(e.getMessage().contains("já cadastrada"));
            assertEquals("João Silva", repo.buscarPorMatricula(1).getNome());
            assertEquals(1, repo.listarTodos().size());
        }
    }

    @Test
    @DisplayName("CT020 - Consultar colaboradores cadastrados")
    void ct020ConsultarColaboradoresCadastrados() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            salvarMassaPadrao(repo);

            List<Colaborador> lista = repo.listarTodos();

            assertEquals(3, lista.size());
            assertEquals(2000, lista.get(0).getSalarioBase(), DELTA);
            ColaboradorComissionado maria = (ColaboradorComissionado) lista.get(1);
            assertEquals(10000, maria.getValorVendas(), DELTA);
            assertEquals(5, maria.getPercentualComissao(), DELTA);
            ColaboradorProducao pedro = (ColaboradorProducao) lista.get(2);
            assertEquals(150, pedro.getQuantidadeProduzida());
            assertEquals(4.5, pedro.getValorPorUnidade(), DELTA);
        }
    }

    @Test
    @DisplayName("CT021 - Alterar colaborador")
    void ct021AlterarColaborador() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));

            Colaborador joao = repo.buscarPorMatricula(1);
            joao.setSalarioBase(2200);
            repo.alterar(joao);

            assertEquals(2200, repo.buscarPorMatricula(1).getSalarioBase(), DELTA);
        }
    }

    @Test
    @DisplayName("CT022 - Excluir colaborador")
    void ct022ExcluirColaborador() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            salvarMassaPadrao(repo);

            repo.excluir(1);

            assertNull(repo.buscarPorMatricula(1));
            List<Colaborador> lista = repo.listarTodos();
            assertEquals(2, lista.size());
            assertEquals("Maria Santos", lista.get(0).getNome());
            assertEquals("Pedro Souza", lista.get(1).getNome());
        }
    }

    @Test
    @DisplayName("CT027 - Manter os dados depois de fechar o sistema")
    void ct027ManterDadosDepoisDeFechar() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            salvarMassaPadrao(repo);
        }

        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            List<Colaborador> lista = repo.listarTodos();
            assertEquals(3, lista.size());
            assertEquals("João Silva", lista.get(0).getNome());
            assertEquals(3000, lista.get(1).calcularSalario(), DELTA);
            assertEquals(2675, lista.get(2).calcularSalario(), DELTA);
        }
    }
}
