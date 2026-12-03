package servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import modelo.ColaboradorComissionado;
import modelo.ColaboradorPadrao;
import modelo.ColaboradorProducao;
import repositorio.ColaboradorRepositorio;

/** Integração entre FolhaPagamento, ColaboradorRepositorio e o banco (fluxo cadastrar, gerar folha e resumo). */
class FolhaPagamentoIntegracaoTest {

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
    void folhaTotalEResumoVindosDoBanco() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            salvarMassaPadrao(repo);
            FolhaPagamento folha = new FolhaPagamento(repo);

            assertEquals(3, folha.gerarFolha().size());
            assertEquals(3, folha.contarColaboradores());
            assertEquals(7675, folha.calcularTotal(), DELTA);
            assertEquals(2675, folha.calcularTotalPorTipo().get("Produção"), DELTA);
            assertTrue(folha.formatarFolha().contains("TOTAL GERAL: R$ 7.675,00"));
            assertTrue(folha.formatarResumo().contains("Comissionado: 1 colaborador(es) - R$ 3.000,00"));
        }
    }

    @Test
    void folhaRefleteAlteracaoEExclusao() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            salvarMassaPadrao(repo);
            FolhaPagamento folha = new FolhaPagamento(repo);

            ColaboradorComissionado maria = (ColaboradorComissionado) repo.buscarPorMatricula(2);
            maria.setValorVendas(15000);
            repo.alterar(maria);
            assertEquals(7925, folha.calcularTotal(), DELTA);

            repo.excluir(3);
            assertEquals(5250, folha.calcularTotal(), DELTA);
            assertEquals(2, folha.contarColaboradores());
        }
    }

    @Test
    void folhaSobreviveAoFechamentoDoBanco() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            salvarMassaPadrao(repo);
        }
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            assertEquals(7675, new FolhaPagamento(repo).calcularTotal(), DELTA);
        }
    }

    @Test
    void comissaoAcimaDe100EntraNaFolha() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            repo.salvar(new ColaboradorComissionado(1, "Ana Lima", 1000, 2000, 150));
            FolhaPagamento folha = new FolhaPagamento(repo);

            assertEquals(4000, folha.calcularTotal(), DELTA);
            String texto = folha.formatarFolha();
            assertTrue(texto.contains("R$ 3.000,00"));
            assertTrue(texto.contains("TOTAL GERAL: R$ 4.000,00"));
        }
    }

    @Test
    void folhaIndividualBuscaOColaboradorPelaMatricula() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            salvarMassaPadrao(repo);
            String texto = new FolhaPagamento(repo).formatarFolhaIndividual(3);

            assertTrue(texto.contains("Matrícula: 3"));
            assertTrue(texto.contains("Nome: Pedro Souza"));
            assertTrue(texto.contains("Tipo: Produção"));
            assertTrue(texto.contains("Salário base: R$ 2.000,00"));
            assertTrue(texto.contains("Adicionais: R$ 675,00"));
            assertTrue(texto.contains("Salário final: R$ 2.675,00"));
            assertFalse(texto.contains("Maria Santos"));
        }
    }

    @Test
    void folhaIndividualAvisaMatriculaInexistente() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            salvarMassaPadrao(repo);
            String texto = new FolhaPagamento(repo).formatarFolhaIndividual(99);
            assertTrue(texto.contains("Nenhum colaborador cadastrado com a matrícula 99."));
        }
    }

    @Test
    void bancoVazioAvisaQueNaoHaColaboradores() {
        try (ColaboradorRepositorio repo = new ColaboradorRepositorio(url())) {
            FolhaPagamento folha = new FolhaPagamento(repo);
            assertEquals(0, folha.contarColaboradores());
            assertEquals(0, folha.calcularTotal(), DELTA);
            assertTrue(folha.formatarFolha().contains("Não há colaboradores cadastrados."));
        }
    }
}
