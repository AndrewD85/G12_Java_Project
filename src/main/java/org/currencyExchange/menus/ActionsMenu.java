package org.currencyExchange.menus;

import org.currencyExchange.currencies.Currency;
import org.currencyExchange.currencies.CurrencyNames;

public class ActionsMenu extends MenuParent {
    public static void printActionsMenu(Currency workingCurrency) {
        CurrencyNames currencyName = workingCurrency.getCurrencyName();

        System.out.println();
        System.out.println("Choose action for " + workingCurrency.getCurrencyName() + " : ");
        System.out.println("1 :Change " + currencyName+ " to" + CurrencyNames.UAH);
        System.out.println("2 :Change "+ CurrencyNames.UAH +" to " + currencyName);
        System.out.println("3 :Change kurs NBU ");
        System.out.println("4 :Show kurs NBU ");
        System.out.println("100: Exit from menu");
        System.out.println("Your choice : ");
    }

    public static void doActionWithCurrency(Currency workingCurrency, int subMenuNumber) {
        switch (subMenuNumber) {
            case 1:
                System.out.println("Enter amount of currency " + workingCurrency.getCurrencyName());
                int amountOfCurrency = getNumberFromConsole();
                workingCurrency.exchangeCurrencyToUAT(amountOfCurrency);
                break;
            case 2:
                System.out.println("Enter amount of " + CurrencyNames.UAH);
                workingCurrency.exchangeUATToCurrency(getNumberFromConsole());
                break;
            case 3:
                System.out.println("Enter new kursNBU for currency " + workingCurrency.getCurrencyName());
                double newKursNBU = getDoubleFromConsole();
                if (newKursNBU >0) {
                    workingCurrency.setKursNBU(newKursNBU);
                } else {
                    System.out.println(" Kurs can not be less 0 ");
                }

                break;
            case 4:
                System.out.println(
                        String.format("KursNBU for %s is %s", workingCurrency.getCurrencyName(),
                                workingCurrency.getKursNBU())
                );
                break;
            default:
                System.out.println("No action with number " + subMenuNumber);

        }
    }
}
