package org.currencyExchange;

import org.currencyExchange.currencies.*;
import org.currencyExchange.menus.ActionsMenu;
import org.currencyExchange.menus.CurrencyMenu;

public class CurrencyExchange {
    public static void main(String[] args) {
        Dollar dollar = new Dollar(40);
        Som som = new Som(0.0001);

        MapOfCurrency.addCurrency(dollar);
        MapOfCurrency.addCurrency(som);
        MapOfCurrency.addCurrency(new Euro(49));

        final int EXIT_NUMBER = 100;

        int numberOfCurrency = 0;
        Currency workingCurrency;


        do {
            CurrencyMenu.printCurrencyMenu();
            numberOfCurrency = CurrencyMenu.getNumberFromConsole();

            if (numberOfCurrency == 0) {
                System.out.println("Wrong currency. Try again!");
            } else if (numberOfCurrency != EXIT_NUMBER) {
//            System.out.println("Number from console = " + numberOfCurrency);
                workingCurrency = CurrencyMenu.getCurrency(numberOfCurrency);

//                System.out.println("Currency name = " + workingCurrency.getCurrencyName()
//                + " kurs = " + workingCurrency.getKursNBU());
                boolean stayInActionsMenu = true;
                do {
                    ActionsMenu.printActionsMenu(workingCurrency);
                    int subMenuNumber = ActionsMenu.getNumberFromConsole();
                    stayInActionsMenu = subMenuNumber != EXIT_NUMBER;
                    if (stayInActionsMenu) {
//                        System.out.println("Menu number = " + subMenuNumber);
                        ActionsMenu.doActionWithCurrency(workingCurrency, subMenuNumber);

                    }
                } while (stayInActionsMenu);
            }
        }
            while (numberOfCurrency != EXIT_NUMBER);

                System.out.println("Goodbye!");
            }
        }
