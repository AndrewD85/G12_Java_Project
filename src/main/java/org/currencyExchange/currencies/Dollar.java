package org.currencyExchange.currencies;

public class Dollar extends Currency implements IRealCurrency{

    public Dollar(double kursNBU) {
        super(kursNBU);

    }

    @Override
    public CurrencyNames getCurrencyName() {
        return CurrencyNames.USD;
    }

    @Override
    public boolean isFreeConverted() {
        return true;
    }
}
