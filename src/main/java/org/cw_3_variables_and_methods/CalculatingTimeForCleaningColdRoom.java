package org.cw_3_variables_and_methods;

public class CalculatingTimeForCleaningColdRoom {
    /*
   Calculating time for room 'Cold room' 2.5x3.5
   (2 Windows)
*/
    public static void main(String[] args) {
        //General variables
        float timeForVacuumCleaner = 1.5f;
        byte timeForMop = 3, timeForWindowMinutes = 5;

        String nameOfRoom_2 = "Cold room";

        double width = 2.5, length = 3.5;
        int numberOfWindows = 2;

        System.out.println("Name of room -> " + nameOfRoom_2);

        String longNameOfRoom_2 = nameOfRoom_2 + " " + width + "x" + length +
                ". Number of windows is " + numberOfWindows;
        System.out.println(longNameOfRoom_2);

        String longNameOfRoom_2_1 = String.format("%s %sx%s. Number of windows = %s", nameOfRoom_2, width, length, numberOfWindows);
        System.out.println(longNameOfRoom_2_1);

        double timeForVacuumCleanerAndMop =
                (timeForVacuumCleaner + timeForMop) * width * length;
        System.out.println(timeForVacuumCleanerAndMop);

        double timeForCleaningWindows = timeForWindowMinutes * numberOfWindows;
        System.out.println(timeForCleaningWindows);

        double totalTime = timeForVacuumCleanerAndMop + timeForCleaningWindows;
        printLikeHeader("Total time = " + totalTime , 10);

        printLikeHeader("The end", 20);
    }

    private static void printLikeHeader(String text, int numberOfSymbols) {
        String symbols = "-".repeat(numberOfSymbols);
        System.out.println(symbols + "  " + text + "  " + symbols);
    }
}

