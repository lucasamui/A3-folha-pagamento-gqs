package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import modelo.ColaboradorComissionado;
import modelo.ColaboradorPadrao;
import modelo.ColaboradorProducao;
import repositorio.ColaboradorRepositorio;

/** Dirige o menu com entradas simuladas (cada String é uma linha digitada). */
class MenuTest {

    private static final double DELTA = 0.001;

    @TempDir
    Path pasta;

    private String executar(ColaboradorRepositorio repo, String... linhas) {
        String entrada = String.join("\n", linhas) + (linhas.length > 0 ? "\n" : "");
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream saida = new PrintStream(bytes, true, StandardCharsets.UTF_8);
        new Menu(repo, new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)), saida)
                .executar();
        return new String(bytes.toByteArray(), StandardCharsets.UTF_8);
    }

    private ColaboradorRepositorio abrir() {
        return new ColaboradorRepositorio("jdbc:sqlite:" + pasta.resolve("folha_teste.db"));
    }

    @Test
    void cadastraOsTresTiposGeraFolhaEResumo() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = executar(repo,
                    "1", "1", "1", "João Silva", "2000",
                    "1", "2", "2", "Maria Santos", "2500", "10000", "5",
                    "1", "3", "3", "Pedro Souza", "2000", "150", "4,5",
                    "5", "6", "0");

            assertEquals(3, repo.listarTodos().size());
            assertTrue(saida.contains("Colaborador cadastrado com sucesso."));
            assertTrue(saida.contains("FOLHA DE PAGAMENTO"));
            assertTrue(saida.contains("RESUMO DA FOLHA"));
            assertTrue(saida.contains("TOTAL GERAL: R$ 7.675,00"));
            assertTrue(saida.contains("Sistema encerrado."));
        }
    }

    @Test
    void entradasInvalidasNaoTravamOMenu() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = executar(repo,
                    "x",                                   // opção inválida
                    "1", "9",                              // tipo inválido
                    "1", "1", "12A", "0", "João", "3000",  // "12A" recusada; depois matrícula 0
                    "1", "1", "1", "Ana", "-5",            // salário negativo
                    "1", "1", "1", "Ana", "2000,50",       // vírgula decimal aceita
                    "0");

            assertTrue(saida.contains("Opção inválida"));
            assertTrue(saida.contains("Tipo inválido"));
            assertTrue(saida.contains("Valor inválido"));
            assertTrue(saida.contains("maior que zero"));
            assertTrue(saida.contains("não pode ser negativo"));
            assertTrue(saida.contains("Sistema encerrado."));
            assertEquals(1, repo.listarTodos().size());
            assertEquals(2000.50, repo.buscarPorMatricula(1).getSalarioBase(), DELTA);
        }
    }

    @Test
    void matriculaDuplicadaEAvisadaAntesDePedirOsOutrosDados() {
        try (ColaboradorRepositorio repo = abrir()) {
            repo.salvar(new ColaboradorPadrao(1, "João", 2000));

            String saida = executar(repo, "1", "1", "1", "0");

            assertTrue(saida.contains("Matrícula já cadastrada"));
            assertFalse(saida.contains("Nome:"));
            assertEquals(1, repo.listarTodos().size());
        }
    }

    @Test
    void percentualAcimaDe100EAceitoNoCadastro() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = executar(repo, "1", "2", "2", "Maria", "1000", "2000", "150", "0");
            assertTrue(saida.contains("Colaborador cadastrado com sucesso."));
            assertEquals(4000, repo.buscarPorMatricula(2).calcularSalario(), DELTA);
        }
    }

    @Test
    void folhaIndividualMostraUmColaboradorOuAvisa() {
        try (ColaboradorRepositorio repo = abrir()) {
            repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));
            String saida = executar(repo,
                    "7", "1",     // existente
                    "7", "99",    // inexistente
                    "7", "abc",   // inválida
                    "0");
            assertTrue(saida.contains("7 - Emitir folha individual"));
            assertTrue(saida.contains("Nome: João Silva"));
            assertTrue(saida.contains("Salário final: R$ 2.000,00"));
            assertTrue(saida.contains("Nenhum colaborador cadastrado com a matrícula 99."));
            assertTrue(saida.contains("Matrícula inválida."));
        }
    }

    @Test
    void quantidadeDecimalERecusadaEPedidaDeNovo() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = executar(repo, "1", "3", "5", "Pedro", "2000", "10,5", "10", "4,5", "0");
            assertTrue(saida.contains("Digite um número inteiro."));
            ColaboradorProducao pedro = (ColaboradorProducao) repo.buscarPorMatricula(5);
            assertEquals(10, pedro.getQuantidadeProduzida());
            assertEquals(2045, pedro.calcularSalario(), DELTA);
        }
    }

    @Test
    void consultaMostraTodosUmOuAvisaQuandoNaoHa() {
        try (ColaboradorRepositorio repo = abrir()) {
            String vazio = executar(repo, "2", "", "0");
            assertTrue(vazio.contains("Não há colaboradores cadastrados."));

            repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));
            String saida = executar(repo,
                    "2", "",      // lista todos
                    "2", "1",     // por matrícula
                    "2", "99",    // inexistente
                    "2", "abc",   // inválida
                    "0");
            assertTrue(saida.contains("João Silva"));
            assertTrue(saida.contains("Colaborador não encontrado."));
            assertTrue(saida.contains("Matrícula inválida."));
        }
    }

    @Test
    void alterarMantemValoresComEnterEAtualizaOsInformados() {
        try (ColaboradorRepositorio repo = abrir()) {
            repo.salvar(new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5));

            String saida = executar(repo, "3", "2", "", "15000", "", "0");

            assertTrue(saida.contains("Colaborador alterado com sucesso."));
            assertEquals(3250, repo.buscarPorMatricula(2).calcularSalario(), DELTA);
        }
    }

    @Test
    void alterarComValorInvalidoNaoMudaOBanco() {
        try (ColaboradorRepositorio repo = abrir()) {
            repo.salvar(new ColaboradorPadrao(1, "João", 2000));

            String saida = executar(repo, "3", "1", "-10", "0");

            assertTrue(saida.contains("não pode ser negativo"));
            assertEquals(2000, repo.buscarPorMatricula(1).getSalarioBase(), DELTA);
        }
    }

    @Test
    void alterarMatriculaInexistenteInformaNaoEncontrado() {
        try (ColaboradorRepositorio repo = abrir()) {
            assertTrue(executar(repo, "3", "7", "0").contains("Colaborador não encontrado."));
        }
    }

    @Test
    void excluirRemoveEDepoisAvisaQueNaoEncontrou() {
        try (ColaboradorRepositorio repo = abrir()) {
            repo.salvar(new ColaboradorPadrao(1, "João", 2000));

            String saida = executar(repo, "4", "1", "4", "1", "0");

            assertTrue(saida.contains("Colaborador excluído com sucesso."));
            assertTrue(saida.contains("Colaborador não encontrado."));
            assertNull(repo.buscarPorMatricula(1));
        }
    }

    @Test
    void fimDaEntradaEncerraSemTravar() {
        try (ColaboradorRepositorio repo = abrir()) {
            assertTrue(executar(repo).contains("Entrada encerrada."));
        }
    }

    @Test
    void menuSemNenhumColaboradorNaoQuebraFolhaNemResumo() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = executar(repo, "5", "6", "0");
            assertNotNull(saida);
            assertTrue(saida.contains("Não há colaboradores cadastrados."));
        }
    }
}
