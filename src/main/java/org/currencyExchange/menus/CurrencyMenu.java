package org.currencyExchange.menus;

import org.currencyExchange.currencies.Currency;
import org.currencyExchange.currencies.CurrencyNames;
import org.currencyExchange.currencies.MapOfCurrency;

public class CurrencyMenu extends MenuParent {
    public static void printCurrencyMenu() {
        System.out.println("");
        System.out.println("Choose currency:");
        System.out.println("1. Dollar");
        System.out.println("2. Euro");
        System.out.println("3. Som");
        System.out.println("100: for Exit");
        System.out.println("Enter your choice:");
    }

    public static Currency getCurrency(int numberOfCurrency) {
        Currency tempCurrency;

        switch (numberOfCurrency) {

            case 1:
//                System.out.println("Dollar");
                tempCurrency = MapOfCurrency.getCurrencyHashMap().get(CurrencyNames.USD);
                break;
            case 2:
//                System.out.println("Euro");
                tempCurrency = MapOfCurrency.getCurrencyHashMap().get(CurrencyNames.EURO);
                break;
            case 3:
//                System.out.println("Som");
                tempCurrency = MapOfCurrency.getCurrencyHashMap().get(CurrencyNames.SOM);
                break;
            default:
                System.out.println("Default currency: Dollar");
                tempCurrency = MapOfCurrency.getCurrencyHashMap().get(CurrencyNames.USD);

        }


        return tempCurrency;
    }
}
