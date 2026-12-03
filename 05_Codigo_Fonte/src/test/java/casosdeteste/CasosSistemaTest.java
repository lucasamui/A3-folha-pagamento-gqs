package casosdeteste;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import modelo.ColaboradorComissionado;
import modelo.ColaboradorPadrao;
import modelo.ColaboradorProducao;
import repositorio.ColaboradorRepositorio;
import ui.Menu;

/**
 * Casos de teste de nível sistema (CT001 a CT003, CT013, CT023 a CT026, CT029, CT031 e CT032) repetidos
 * de forma automática, digitando no menu. A execução manual, com prints, continua sendo a
 * evidência dos testes de aceitação.
 */
class CasosSistemaTest {

    private static final double DELTA = 0.001;

    @TempDir
    Path pasta;

    private ColaboradorRepositorio abrir() {
        return new ColaboradorRepositorio("jdbc:sqlite:" + pasta.resolve("folha_teste.db"));
    }

    private String digitar(ColaboradorRepositorio repo, String... linhas) {
        String entrada = String.join("\n", linhas) + "\n";
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream saida = new PrintStream(bytes, true, StandardCharsets.UTF_8);
        new Menu(repo, new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)), saida)
                .executar();
        return new String(bytes.toByteArray(), StandardCharsets.UTF_8);
    }

    private static void cadastrarMassaPadrao(ColaboradorRepositorio repo) {
        repo.salvar(new ColaboradorPadrao(1, "João Silva", 2000));
        repo.salvar(new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5));
        repo.salvar(new ColaboradorProducao(3, "Pedro Souza", 2000, 150, 4.5));
    }

    private static int ocorrencias(String texto, String trecho) {
        int total = 0;
        for (int i = texto.indexOf(trecho); i >= 0; i = texto.indexOf(trecho, i + 1)) {
            total++;
        }
        return total;
    }

    @Test
    @DisplayName("CT001 - Cadastrar colaborador Padrão")
    void ct001CadastrarPadrao() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = digitar(repo,
                    "1", "1", "1", "João Silva", "2000", "2", "", "0");
            assertTrue(saida.contains("Colaborador cadastrado com sucesso."));
            assertTrue(saida.contains("Nome: João Silva | Tipo: Padrão | Salário Base: R$ 2.000,00"));
        }
    }

    @Test
    @DisplayName("CT002 - Cadastrar colaborador Comissionado")
    void ct002CadastrarComissionado() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = digitar(repo,
                    "1", "2", "2", "Maria Santos", "2500", "10000", "5", "2", "", "0");
            assertTrue(saida.contains("Valor das vendas"));
            assertTrue(saida.contains("Percentual de comissão"));
            assertTrue(saida.contains("Colaborador cadastrado com sucesso."));
            assertTrue(saida.contains("Maria Santos"));
            assertTrue(saida.contains("Vendas: R$ 10.000,00 | Comissão: 5%"));
        }
    }

    @Test
    @DisplayName("CT003 - Cadastrar colaborador Produção")
    void ct003CadastrarProducao() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = digitar(repo,
                    "1", "3", "3", "Pedro Souza", "2000", "150", "4,50", "2", "", "0");
            assertTrue(saida.contains("Quantidade produzida"));
            assertTrue(saida.contains("Valor por unidade"));
            assertTrue(saida.contains("Colaborador cadastrado com sucesso."));
            assertTrue(saida.contains("Quantidade: 150 | Valor por unidade: R$ 4,50"));
        }
    }

    @Test
    @DisplayName("CT013 - Digitar letras em campo numérico")
    void ct013DigitarLetrasEmCampoNumerico() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = digitar(repo,
                    "A",
                    "1", "1", "12A", "4", "Ana Lima", "abc", "2000",
                    "0");
            assertTrue(saida.contains("Opção inválida"));
            assertEquals(2, ocorrencias(saida, "Valor inválido"));
            assertTrue(saida.contains("Sistema encerrado."));
            assertTrue(repo.buscarPorMatricula(4) != null);
        }
    }

    @Test
    @DisplayName("CT023 - Gerar folha de pagamento")
    void ct023GerarFolha() {
        try (ColaboradorRepositorio repo = abrir()) {
            cadastrarMassaPadrao(repo);
            String saida = digitar(repo, "5", "0");
            assertTrue(saida.contains("João Silva"));
            assertTrue(saida.contains("Maria Santos"));
            assertTrue(saida.contains("Pedro Souza"));
            assertTrue(saida.contains("R$ 2.000,00"));
            assertTrue(saida.contains("R$ 3.000,00"));
            assertTrue(saida.contains("R$ 2.675,00"));
        }
    }

    @Test
    @DisplayName("CT024 - Gerar folha sem colaboradores")
    void ct024GerarFolhaSemColaboradores() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = digitar(repo, "5", "0");
            assertTrue(saida.contains("Não há colaboradores cadastrados."));
            assertTrue(saida.contains("Sistema encerrado."));
        }
    }

    @Test
    @DisplayName("CT025 - Calcular o total da folha")
    void ct025CalcularTotalDaFolha() {
        try (ColaboradorRepositorio repo = abrir()) {
            cadastrarMassaPadrao(repo);
            assertTrue(digitar(repo, "5", "0").contains("TOTAL GERAL: R$ 7.675,00"));
        }
    }

    @Test
    @DisplayName("CT026 - Emitir resumo por tipo")
    void ct026EmitirResumoPorTipo() {
        try (ColaboradorRepositorio repo = abrir()) {
            cadastrarMassaPadrao(repo);
            String saida = digitar(repo, "6", "0");
            assertTrue(saida.contains("Colaboradores: 3"));
            assertTrue(saida.contains("TOTAL GERAL: R$ 7.675,00"));
            assertTrue(saida.contains("Padrão: 1 colaborador(es) - R$ 2.000,00"));
            assertTrue(saida.contains("Comissionado: 1 colaborador(es) - R$ 3.000,00"));
            assertTrue(saida.contains("Produção: 1 colaborador(es) - R$ 2.675,00"));
        }
    }

    @Test
    @DisplayName("CT029 - Usar o sistema pelo menu")
    void ct029UsarOSistemaPeloMenu() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = digitar(repo,
                    "1", "1", "1", "João Silva", "2000",   // cadastrar
                    "2", "1",                              // consultar
                    "3", "1", "2200",                      // alterar
                    "4", "1",                              // excluir
                    "5", "6", "0");                        // folha e resumo
            assertTrue(saida.contains("Colaborador cadastrado com sucesso."));
            assertTrue(saida.contains("Colaborador alterado com sucesso."));
            assertTrue(saida.contains("Colaborador excluído com sucesso."));
            assertTrue(saida.contains("FOLHA DE PAGAMENTO"));
            assertTrue(saida.contains("RESUMO DA FOLHA"));
            assertNull(repo.buscarPorMatricula(1));
        }
    }

    @Test
    @DisplayName("CT032 - Emitir folha individual por matrícula")
    void ct032EmitirFolhaIndividual() {
        try (ColaboradorRepositorio repo = abrir()) {
            cadastrarMassaPadrao(repo);
            String saida = digitar(repo, "7", "2", "7", "99", "0");
            assertTrue(saida.contains("FOLHA INDIVIDUAL"));
            assertTrue(saida.contains("Matrícula: 2"));
            assertTrue(saida.contains("Nome: Maria Santos"));
            assertTrue(saida.contains("Tipo: Comissionado"));
            assertTrue(saida.contains("Salário base: R$ 2.500,00"));
            assertTrue(saida.contains("Adicionais: R$ 500,00"));
            assertTrue(saida.contains("Salário final: R$ 3.000,00"));
            assertTrue(saida.contains("Nenhum colaborador cadastrado com a matrícula 99."));
            assertTrue(!saida.contains("João Silva") && !saida.contains("Pedro Souza"));
        }
    }

    @Test
    @DisplayName("CT031 - Recusar quantidade produzida com casas decimais")
    void ct031RecusarQuantidadeComCasasDecimais() {
        try (ColaboradorRepositorio repo = abrir()) {
            String saida = digitar(repo,
                    "1", "3", "5", "Carlos Dias", "2000", "10,5", "10", "4,5", "0");
            assertTrue(saida.contains("Digite um número inteiro."));
            assertEquals(10,
                    ((ColaboradorProducao) repo.buscarPorMatricula(5)).getQuantidadeProduzida());
        }
    }
}
