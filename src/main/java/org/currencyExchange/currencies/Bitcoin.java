package org.currencyExchange.currencies;

public class Bitcoin extends Currency{

    public Bitcoin(double kursNBU) {
        super(kursNBU);
    }

    @Override
    public CurrencyNames getCurrencyName() {
        return CurrencyNames.Bitcoin;
    }

    @Override
    public double exchangeUATToCurrency(int amountOfUAH) {
        System.out.println("This operation is forbidden");
        return amountOfUAH;
    }
}
