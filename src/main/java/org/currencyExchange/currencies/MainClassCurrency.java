package org.currencyExchange.currencies;

public class MainClassCurrency {
    public static void main(String[] args) {
        Dollar dollar = new Dollar(38.2);
        System.out.println(dollar.getKursNBU());
        System.out.println(dollar.getMarga());
        dollar.exchangeCurrencyToUAT(100);
        dollar.exchangeUATToCurrency(4000);

        Euro euro = new Euro(49);
        euro.exchangeCurrencyToUAT(100);

        Som som = new Som (0.0001);
        som.exchangeCurrencyToUAT(100);
        System.out.println("Dollar = " + dollar.isFreeConverted());
        System.out.println("Som = " + som.isFreeConverted());

        Bitcoin bitcoin = new Bitcoin(10000);
        bitcoin.exchangeCurrencyToUAT(10);
        bitcoin.exchangeUATToCurrency(1000);
    }
}
