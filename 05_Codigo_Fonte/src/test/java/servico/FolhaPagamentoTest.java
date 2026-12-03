package servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import modelo.Colaborador;
import modelo.ColaboradorComissionado;
import modelo.ColaboradorPadrao;
import modelo.ColaboradorProducao;

/** Testes unitários das contas da folha, feitas sobre uma lista (sem banco de dados). */
class FolhaPagamentoTest {

    private static final double DELTA = 0.001;

    private static List<Colaborador> massa() {
        List<Colaborador> lista = new ArrayList<>();
        lista.add(new ColaboradorPadrao(1, "João Silva", 2000));
        lista.add(new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5));
        lista.add(new ColaboradorProducao(3, "Pedro Souza", 2000, 150, 4.5));
        return lista;
    }

    @Test
    void totalGeralSomaTodosOsSalariosFinais() {
        assertEquals(7675, FolhaPagamento.calcularTotal(massa()), DELTA);
    }

    @Test
    void totalPorTipoSeparaOsTresTipos() {
        Map<String, Double> totais = FolhaPagamento.calcularTotalPorTipo(massa());
        assertEquals(2000, totais.get("Padrão"), DELTA);
        assertEquals(3000, totais.get("Comissionado"), DELTA);
        assertEquals(2675, totais.get("Produção"), DELTA);
    }

    @Test
    void quantidadePorTipoContaCadaTipo() {
        Map<String, Integer> quantidades = FolhaPagamento.contarPorTipo(massa());
        assertEquals(1, quantidades.get("Padrão").intValue());
        assertEquals(1, quantidades.get("Comissionado").intValue());
        assertEquals(1, quantidades.get("Produção").intValue());
    }

    @Test
    void listaVaziaTemTotalZeroEAvisaQueNaoHaColaboradores() {
        List<Colaborador> vazia = new ArrayList<>();
        assertEquals(0, FolhaPagamento.calcularTotal(vazia), DELTA);
        assertEquals(0, FolhaPagamento.calcularTotalPorTipo(vazia).get("Produção"), DELTA);
        assertTrue(FolhaPagamento.formatarFolha(vazia).contains("Não há colaboradores cadastrados."));
        assertTrue(FolhaPagamento.formatarResumo(vazia).contains("Não há colaboradores cadastrados."));
    }

    @Test
    void folhaDetalhadaMostraTodosOsCamposETotal() {
        String texto = FolhaPagamento.formatarFolha(massa());
        assertTrue(texto.contains("Matrícula"));
        assertTrue(texto.contains("Adicionais"));
        assertTrue(texto.contains("João Silva"));
        assertTrue(texto.contains("R$ 500,00"));
        assertTrue(texto.contains("R$ 2.675,00"));
        assertTrue(texto.contains("TOTAL GERAL: R$ 7.675,00"));
    }

    @Test
    void resumoMostraQuantidadeTotaisPorTipoETotalGeral() {
        String texto = FolhaPagamento.formatarResumo(massa());
        assertTrue(texto.contains("Colaboradores: 3"));
        assertTrue(texto.contains("Padrão: 1 colaborador(es) - R$ 2.000,00"));
        assertTrue(texto.contains("Comissionado: 1 colaborador(es) - R$ 3.000,00"));
        assertTrue(texto.contains("Produção: 1 colaborador(es) - R$ 2.675,00"));
        assertTrue(texto.contains("TOTAL GERAL: R$ 7.675,00"));
    }

    /** Tipo criado só para o teste: a folha não pode quebrar com um tipo que ela não conhece (RNF004). */
    private static class ColaboradorBonus extends Colaborador {

        ColaboradorBonus(int matricula, String nome, double base) {
            super(matricula, nome, base);
        }

        @Override
        public double calcularSalario() {
            return getSalarioBase() + 100;
        }

        @Override
        public String getTipo() {
            return "Bonus";
        }
    }

    @Test
    void novoTipoEntraNaFolhaNoTotalENoResumo() {
        List<Colaborador> lista = massa();
        lista.add(new ColaboradorBonus(4, "Carla", 1000));

        assertEquals(8775, FolhaPagamento.calcularTotal(lista), DELTA);
        assertEquals(1100, FolhaPagamento.calcularTotalPorTipo(lista).get("Bonus"), DELTA);
        assertTrue(FolhaPagamento.formatarResumo(lista).contains("Bonus: 1 colaborador(es) - R$ 1.100,00"));
    }

    @Test
    void folhaIndividualMostraOsDadosDoColaborador() {
        String texto = FolhaPagamento.formatarFolhaIndividual(
                new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5));
        assertTrue(texto.contains("FOLHA INDIVIDUAL"));
        assertTrue(texto.contains("Matrícula: 2"));
        assertTrue(texto.contains("Nome: Maria Santos"));
        assertTrue(texto.contains("Tipo: Comissionado"));
        assertTrue(texto.contains("Salário base: R$ 2.500,00"));
        assertTrue(texto.contains("Adicionais: R$ 500,00"));
        assertTrue(texto.contains("Salário final: R$ 3.000,00"));
    }

    @Test
    void totalQuePassaDoLimiteERecusado() {
        List<Colaborador> lista = new ArrayList<>();
        lista.add(new ColaboradorPadrao(1, "João Silva", 1e308));
        lista.add(new ColaboradorPadrao(2, "Ana Lima", 1e308));
        assertThrows(IllegalArgumentException.class, () -> FolhaPagamento.calcularTotal(lista));
        assertThrows(IllegalArgumentException.class, () -> FolhaPagamento.calcularTotalPorTipo(lista));
    }

    @Test
    void repositorioNuloERejeitado() {
        assertThrows(IllegalArgumentException.class, () -> new FolhaPagamento(null));
    }
}
