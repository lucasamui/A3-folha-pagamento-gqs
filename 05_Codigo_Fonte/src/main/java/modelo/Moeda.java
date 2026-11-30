package modelo;

import java.util.Locale;

/** Formata valores em reais no padrão brasileiro (ex.: R$ 7.675,00). */
public final class Moeda {

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private Moeda() {
    }

    /**
     * Formata um valor em reais com duas casas decimais.
     * @param valor valor em reais
     * @return texto no formato "R$ 1.234,56"
     */
    public static String formatar(double valor) {
        return String.format(PT_BR, "R$ %,.2f", valor);
    }

    /** Formata um percentual sem casas inúteis (5 vira "5%", 2.5 vira "2,5%"). */
    public static String formatarPercentual(double valor) {
        String texto = java.math.BigDecimal.valueOf(valor).stripTrailingZeros().toPlainString();
        return texto.replace('.', ',') + "%";
    }
}
