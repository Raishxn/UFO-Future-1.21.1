package com.raishxn.ufo.util;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class NumberFormattingUtil {

    private static final ThreadLocal<DecimalFormat> COMPACT_FORMAT =
            ThreadLocal.withInitial(() -> new DecimalFormat("#.##"));
    private static final String[] SI_UNITS = {"", "K", "M", "G", "T", "P", "E"}; // Base 1000

    // Formato com separador de milhares (ex: 1.024.000)
    private static final ThreadLocal<NumberFormat> DETAILED_FORMAT =
            ThreadLocal.withInitial(() -> NumberFormat.getNumberInstance(Locale.US));

    /**
     * Formata um número grande em uma forma compacta (ex: 1.2M, 3.5G).
     * Usa base 1024 para cálculos de bytes (KiB, MiB, GiB), mas exibe com K, M, G.
     */
    public static String formatBytes(long bytes) {
        if (bytes < 1024) return Long.toString(bytes);
        int unit = (int) (Math.log(bytes) / Math.log(1024));
        if (unit >= SI_UNITS.length) {
            unit = SI_UNITS.length - 1;
        }
        double value = bytes / Math.pow(1024, unit);
        return COMPACT_FORMAT.get().format(value) + SI_UNITS[unit];
    }

    /**
     * Formata um número com separadores de milhar.
     */
    public static String formatNumberWithCommas(long number) {
        return DETAILED_FORMAT.get().format(number);
    }
}