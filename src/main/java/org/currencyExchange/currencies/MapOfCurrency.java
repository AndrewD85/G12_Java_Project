package org.currencyExchange.currencies;

import java.util.HashMap;

public class MapOfCurrency {
    private static HashMap<CurrencyNames, Currency> currencyHashMap = new HashMap<>();

    public static void addCurrency (Currency currency) {
        currencyHashMap.put(currency.getCurrencyName(), currency);
    }
    public static HashMap<CurrencyNames, Currency> getCurrencyHashMap() {
        return currencyHashMap;
    }

}
