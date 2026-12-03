package modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ColaboradorTest {

    private static final double DELTA = 0.001;

    // ---------- cálculo de salário ----------

    @Test
    void padraoPagaApenasSalarioBase() {
        ColaboradorPadrao c = new ColaboradorPadrao(1, "João Silva", 2000);
        assertEquals(2000, c.calcularSalario(), DELTA);
        assertEquals(0, c.getAdicional(), DELTA);
        assertEquals("Padrão", c.getTipo());
    }

    @Test
    void comissionadoSomaVendasVezesPercentualDividido100() {
        ColaboradorComissionado c = new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5);
        assertEquals(3000, c.calcularSalario(), DELTA);
        assertEquals(500, c.getAdicional(), DELTA);
        assertEquals("Comissionado", c.getTipo());
    }

    @Test
    void producaoSomaQuantidadeVezesValorPorUnidade() {
        ColaboradorProducao c = new ColaboradorProducao(3, "Pedro Souza", 2000, 150, 4.5);
        assertEquals(2675, c.calcularSalario(), DELTA);
        assertEquals(675, c.getAdicional(), DELTA);
        assertEquals("Produção", c.getTipo());
    }

    @Test
    void comissionadoSemVendasRecebeSoOBase() {
        ColaboradorComissionado c = new ColaboradorComissionado(2, "Maria", 2500, 0, 5);
        assertEquals(2500, c.calcularSalario(), DELTA);
    }

    @Test
    void producaoSemProducaoRecebeSoOBase() {
        ColaboradorProducao c = new ColaboradorProducao(3, "Pedro", 2000, 0, 50);
        assertEquals(2000, c.calcularSalario(), DELTA);
    }

    // ---------- validações de matrícula e nome ----------

    @Test
    void matriculaZeroERejeitada() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorPadrao(0, "Ana", 1000));
        assertTrue(e.getMessage().contains("maior que zero"));
    }

    @Test
    void matriculaNegativaERejeitada() {
        assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorPadrao(-5, "Ana", 1000));
    }

    @Test
    void nomeNuloERejeitado() {
        assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorPadrao(1, null, 1000));
    }

    @Test
    void nomeEmBrancoERejeitado() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorPadrao(1, "   ", 1000));
        assertTrue(e.getMessage().contains("Nome"));
    }

    @Test
    void nomeETratadoSemEspacosNasPontas() {
        ColaboradorPadrao c = new ColaboradorPadrao(1, "  Ana  ", 1000);
        assertEquals("Ana", c.getNome());
    }

    // ---------- validações de valores ----------

    @Test
    void salarioBaseNegativoERejeitado() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorPadrao(1, "Ana", -1));
        assertTrue(e.getMessage().contains("Salário base"));
    }

    @Test
    void salarioBaseNaNERejeitado() {
        assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorPadrao(1, "Ana", Double.NaN));
    }

    @Test
    void salarioBaseZeroEAceito() {
        assertEquals(0, new ColaboradorPadrao(1, "Ana", 0).calcularSalario(), DELTA);
    }

    @Test
    void vendasNegativasSaoRejeitadas() {
        assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorComissionado(1, "Ana", 1000, -1, 5));
    }

    @Test
    void percentualNegativoERejeitado() {
        assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorComissionado(1, "Ana", 1000, 100, -1));
    }

    @Test
    void quantidadeNegativaERejeitada() {
        assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorProducao(1, "Ana", 1000, -1, 10));
    }

    @Test
    void valorPorUnidadeNegativoERejeitado() {
        assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorProducao(1, "Ana", 1000, 10, -1));
    }

    // ---------- setters ----------

    @Test
    void setSalarioBaseInvalidoMantemValorAnterior() {
        ColaboradorPadrao c = new ColaboradorPadrao(1, "Ana", 1000);
        assertThrows(IllegalArgumentException.class, () -> c.setSalarioBase(-10));
        assertEquals(1000, c.getSalarioBase(), DELTA);
    }

    @Test
    void alterarVendasRecalculaSalario() {
        ColaboradorComissionado c = new ColaboradorComissionado(2, "Maria", 2500, 10000, 5);
        c.setValorVendas(15000);
        assertEquals(3250, c.calcularSalario(), DELTA);
    }

    @Test
    void alterarPercentualRecalculaSalario() {
        ColaboradorComissionado c = new ColaboradorComissionado(2, "Maria", 2500, 10000, 5);
        c.setPercentualComissao(10);
        assertEquals(3500, c.calcularSalario(), DELTA);
    }

    @Test
    void alterarQuantidadeRecalculaSalario() {
        ColaboradorProducao c = new ColaboradorProducao(3, "Pedro", 2000, 150, 4.5);
        c.setQuantidadeProduzida(200);
        assertEquals(2900, c.calcularSalario(), DELTA);
    }

    @Test
    void alterarValorPorUnidadeRecalculaSalario() {
        ColaboradorProducao c = new ColaboradorProducao(3, "Pedro", 2000, 150, 60);
        assertEquals(11000, c.calcularSalario(), DELTA);
        c.setValorPorUnidade(10);
        assertEquals(3500, c.calcularSalario(), DELTA);
    }

    @Test
    void settersEspecificosRejeitamValoresNegativos() {
        ColaboradorComissionado cc = new ColaboradorComissionado(2, "Maria", 2500, 10000, 5);
        assertThrows(IllegalArgumentException.class, () -> cc.setValorVendas(-1));
        assertThrows(IllegalArgumentException.class, () -> cc.setPercentualComissao(-1));
        ColaboradorProducao cp = new ColaboradorProducao(3, "Pedro", 2000, 150, 50);
        assertThrows(IllegalArgumentException.class, () -> cp.setQuantidadeProduzida(-1));
        assertThrows(IllegalArgumentException.class, () -> cp.setValorPorUnidade(-1));
    }

    // ---------- RN009: percentual não negativo, sem teto ----------

    @Test
    void percentualAcimaDe100EAceito() {
        // regressão: base 1.000, vendas 2.000, comissão 150% -> adicional 3.000, final 4.000
        ColaboradorComissionado c = new ColaboradorComissionado(1, "Ana", 1000, 2000, 150);
        assertEquals(3000, c.getAdicional(), DELTA);
        assertEquals(4000, c.calcularSalario(), DELTA);
    }

    @Test
    void setPercentualAcimaDe100EAceito() {
        ColaboradorComissionado c = new ColaboradorComissionado(2, "Maria", 2500, 10000, 5);
        c.setPercentualComissao(100.01);
        assertEquals(100.01, c.getPercentualComissao(), DELTA);
    }

    @Test
    void percentualZeroECemSaoAceitos() {
        assertEquals(1000, new ColaboradorComissionado(1, "Ana", 1000, 500, 0).calcularSalario(), DELTA);
        assertEquals(1500, new ColaboradorComissionado(2, "Bia", 1000, 500, 100).calcularSalario(), DELTA);
    }

    // ---------- estouro numérico (valores muito altos) ----------

    @Test
    void valoresQueEstouramOCalculoSaoRecusados() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorComissionado(1, "Ana", 1000, 1e308, 1e300));
        assertTrue(e.getMessage().contains("muito altos"));
        assertThrows(IllegalArgumentException.class,
                () -> new ColaboradorProducao(2, "Pedro", 1000, 1000, Double.MAX_VALUE));
    }

    @Test
    void settersDoComissionadoQueEstouramMantemOValorAnterior() {
        ColaboradorComissionado c = new ColaboradorComissionado(2, "Maria", 2500, 10000, 300);
        assertThrows(IllegalArgumentException.class, () -> c.setValorVendas(Double.MAX_VALUE));
        assertThrows(IllegalArgumentException.class, () -> c.setPercentualComissao(1e307));
        assertEquals(10000, c.getValorVendas(), DELTA);
        assertEquals(300, c.getPercentualComissao(), DELTA);

        ColaboradorComissionado alto = new ColaboradorComissionado(3, "Bia", 0, 1e308, 100);
        assertThrows(IllegalArgumentException.class, () -> alto.setSalarioBase(1e308));
        assertEquals(0, alto.getSalarioBase(), DELTA);
    }

    @Test
    void settersDaProducaoQueEstouramMantemOValorAnterior() {
        ColaboradorProducao c = new ColaboradorProducao(3, "Pedro", 2000, 2, 1e307);
        assertThrows(IllegalArgumentException.class, () -> c.setQuantidadeProduzida(100));
        assertEquals(2, c.getQuantidadeProduzida());
        assertThrows(IllegalArgumentException.class, () -> c.setValorPorUnidade(Double.MAX_VALUE));
        assertEquals(1e307, c.getValorPorUnidade(), 1e300);
    }

    // ---------- RN010: valores em reais com duas casas ----------

    @Test
    void salarioFinalEMostradoArredondadoEmDuasCasas() {
        // 1000 + 1234,56 x 3% = 1037,0368 -> R$ 1.037,04
        ColaboradorComissionado c = new ColaboradorComissionado(1, "Ana", 1000, 1234.56, 3);
        assertEquals("R$ 1.037,04", Moeda.formatar(c.calcularSalario()));
        assertTrue(c.toString().contains("R$ 1.037,04"));
    }

    // ---------- apresentação ----------

    @Test
    void toStringMostraTipoESalarioFinalFormatado() {
        String texto = new ColaboradorComissionado(2, "Maria Santos", 2500, 10000, 5).toString();
        assertTrue(texto.contains("Maria Santos"));
        assertTrue(texto.contains("Comissionado"));
        assertTrue(texto.contains("R$ 3.000,00"));
    }

    @Test
    void moedaUsaPadraoBrasileiro() {
        assertEquals("R$ 7.675,00", Moeda.formatar(7675));
        assertEquals("R$ 0,50", Moeda.formatar(0.5));
    }
}
