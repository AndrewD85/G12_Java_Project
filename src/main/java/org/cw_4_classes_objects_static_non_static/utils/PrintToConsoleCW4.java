package org.cw_4_classes_objects_static_non_static.utils;

public class PrintToConsoleCW4 {
    /**
     * Print text with "*"
     * @param text
     */

    public static void printToConsoleCW4 (String text){
        String symbols = "*".repeat(10);
        System.out.println(symbols + " " + text + " " + symbols);
    }

    /**
     *   totalValue -> ****** TOTAL VALUE = [totalValue] ************
     */

    public static void printTotalValueLikeHeader(String totalValue){
        printToConsoleCW4("TOTAL VALUE = " + totalValue);
    }

}
