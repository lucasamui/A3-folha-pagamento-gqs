package casosdeteste;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import modelo.Colaborador;
import modelo.ColaboradorComissionado;
import modelo.ColaboradorPadrao;
import modelo.ColaboradorProducao;
import modelo.Moeda;
import servico.FolhaPagamento;

/** Casos de teste de nível unitário (CT005 a CT018 e CT030) e o CT028 (revisão técnica) do documento Casos_de_Teste. */
class CasosUnitariosTest {

    private static final double DELTA = 0.001;

    private static String erroDe(Executable criacao) {
        return assertThrows(IllegalArgumentException.class, criacao).getMessage();
    }

    @Test
    @DisplayName("CT005 - Recusar nome vazio")
    void ct005RecusarNomeVazio() {
        assertTrue(erroDe(() -> new ColaboradorPadrao(1, "", 2000)).contains("Nome é obrigatório"));
    }

    @Test
    @DisplayName("CT006 - Recusar nome só com espaços")
    void ct006RecusarNomeSoComEspacos() {
        assertTrue(erroDe(() -> new ColaboradorPadrao(1, "   ", 2000)).contains("Nome é obrigatório"));
    }

    @Test
    @DisplayName("CT007 - Recusar salário base negativo")
    void ct007RecusarSalarioBaseNegativo() {
        assertTrue(erroDe(() -> new ColaboradorPadrao(1, "João Silva", -100)).contains("Salário base"));
    }

    @Test
    @DisplayName("CT008 - Recusar valor de vendas negativo")
    void ct008RecusarVendasNegativas() {
        assertTrue(erroDe(() -> new ColaboradorComissionado(2, "Maria Santos", 2500, -500, 5))
                .contains("vendas"));
    }

    @Test
    @DisplayName("CT009 - Recusar percentual negativo")
    void ct009RecusarPercentualNegativo() {
        assertTrue(erroDe(() -> new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, -5))
                .contains("Percentual"));
    }

    @Test
    @DisplayName("CT010 - Aceitar percentual acima de 100")
    void ct010AceitarPercentualAcimaDe100() {
        ColaboradorComissionado c = new ColaboradorComissionado(2, "Maria Santos", 1000, 2000, 150);
        assertEquals(3000, c.getAdicional(), DELTA);
        assertEquals(4000, c.calcularSalario(), DELTA);
    }

    @Test
    @DisplayName("CT011 - Recusar quantidade produzida negativa")
    void ct011RecusarQuantidadeNegativa() {
        assertTrue(erroDe(() -> new ColaboradorProducao(3, "Pedro Souza", 2000, -10, 4.5))
                .contains("Quantidade"));
    }

    @Test
    @DisplayName("CT012 - Recusar valor por unidade negativo")
    void ct012RecusarValorPorUnidadeNegativo() {
        assertTrue(erroDe(() -> new ColaboradorProducao(3, "Pedro Souza", 2000, 150, -2))
                .contains("Valor por unidade"));
    }

    @Test
    @DisplayName("CT014 - Calcular salário do colaborador Padrão")
    void ct014CalcularSalarioPadrao() {
        assertEquals(2000, new ColaboradorPadrao(1, "João Silva", 2000).calcularSalario(), DELTA);
    }

    @Test
    @DisplayName("CT015 - Calcular salário do colaborador Comissionado")
    void ct015CalcularSalarioComissionado() {
        assertEquals(3000,
                new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5).calcularSalario(), DELTA);
    }

    @Test
    @DisplayName("CT016 - Calcular salário do colaborador Produção")
    void ct016CalcularSalarioProducao() {
        assertEquals(2675,
                new ColaboradorProducao(3, "Pedro Souza", 2000, 150, 4.5).calcularSalario(), DELTA);
    }

    @Test
    @DisplayName("CT017 - Calcular salário com adicionais zerados")
    void ct017CalcularSalarioComAdicionaisZerados() {
        assertEquals(2500,
                new ColaboradorComissionado(2, "Maria Santos", 2500, 0, 5).calcularSalario(), DELTA);
        assertEquals(2000,
                new ColaboradorProducao(3, "Pedro Souza", 2000, 0, 4.5).calcularSalario(), DELTA);
    }

    @Test
    @DisplayName("CT018 - Arredondar valores em duas casas decimais")
    void ct018ArredondarEmDuasCasas() {
        ColaboradorComissionado c = new ColaboradorComissionado(1, "Ana Lima", 1000, 1234.56, 3);
        assertEquals("R$ 1.037,04", Moeda.formatar(c.calcularSalario()));
    }

    @Test
    @DisplayName("CT030 - Recusar matrícula zero ou negativa")
    void ct030RecusarMatriculaZeroOuNegativa() {
        assertTrue(erroDe(() -> new ColaboradorPadrao(0, "João Silva", 2000)).contains("Matrícula inválida"));
        assertTrue(erroDe(() -> new ColaboradorPadrao(-5, "João Silva", 2000)).contains("Matrícula inválida"));
    }

    /** Classe criada só para o CT028: um tipo novo, sem alterar nenhuma classe de cálculo existente. */
    private static class ColaboradorHorista extends Colaborador {

        ColaboradorHorista(int matricula, String nome, double salarioBase) {
            super(matricula, nome, salarioBase);
        }

        @Override
        public double calcularSalario() {
            return getSalarioBase() + 50;
        }

        @Override
        public String getTipo() {
            return "Horista";
        }
    }

    @Test
    @DisplayName("CT028 - Incluir novo tipo sem alterar os cálculos (a conferência no Git é manual)")
    void ct028IncluirNovoTipoSemAlterarCalculos() {
        List<Colaborador> lista = new ArrayList<>();
        lista.add(new ColaboradorPadrao(1, "João Silva", 2000));
        lista.add(new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5));
        lista.add(new ColaboradorProducao(3, "Pedro Souza", 2000, 150, 4.5));
        lista.add(new ColaboradorHorista(4, "Carlos Dias", 1000));

        assertEquals(8725, FolhaPagamento.calcularTotal(lista), DELTA);
        assertEquals(1050, FolhaPagamento.calcularTotalPorTipo(lista).get("Horista"), DELTA);
        assertTrue(FolhaPagamento.formatarFolha(lista).contains("Carlos Dias"));
    }
}
