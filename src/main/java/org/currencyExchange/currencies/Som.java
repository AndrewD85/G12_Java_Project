package org.currencyExchange.currencies;

public class Som extends Currency implements IRealCurrency {

    public Som(double kursNBU) {
        super(kursNBU);
    }

    @Override
   public CurrencyNames getCurrencyName() {
        return CurrencyNames.SOM;
    }

    @Override
    public boolean isFreeConverted() {
        return false;
    }

}
