package org.example;

public class Converter {

    private static final double usd_now = 76.62;
    private static final double eur_now = 90.0;

    public static double rubToUsd(double rub) {
        return rub / usd_now;
    }

    public static double usdToRub(double usd) {
        return usd * usd_now;
    }

    public static double rubToEur(double rub) {
        return rub / eur_now;
    }
    public static double eurToRub(double eur) {
        return eur * eur_now;
    }
}
