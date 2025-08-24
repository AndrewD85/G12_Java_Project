package org.currencyExchange.currencies;

public class Euro extends Currency implements IRealCurrency{

    public Euro(double kursNBU) {
        super(kursNBU);
    }

    @Override
    public CurrencyNames getCurrencyName() {
        return CurrencyNames.EURO;
    }

    @Override
    public boolean isFreeConverted() {
        return true;
    }
}
