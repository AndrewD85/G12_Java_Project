package org.hw2;

public class CalculatingTimeForGarageAndKitchen {

    public static void main(String[] args) {
        //General variables
//        for 1 square meter of room we need 1.5 minute to clean it by vacuum cleaner
        float timeForVacuumCleanerOneMeter = 1.5f;
// for 1 square meter of room we need 3 minute to clean it by mop
        float timeForMopCleanerOneMeter = 3;
// for 1 square meter of gate we need 0.5 minute to wash it by Karcher
        float timeForCleanerGateOneMeter = 0.5f;
// for wipe the dust on one piece of furniture we need 1 minute
        float timeForWipeOnePiece = 1f;
//  for clean the window we need 5 minutes
        float timeForCleanOneWindow = 5f;
        // Floor should be cleaned by Karcher (time is 2 times less than for mop)
        float timeForFloorCleanerKarcher = timeForMopCleanerOneMeter / 2;
        // Wash dishes (time for washing 1 dish is middle between time for mop and cleaning the window)
        float timeForWashOneDish = (timeForMopCleanerOneMeter + timeForCleanOneWindow) / 2;
// Garage 3.5x6 (1 gate (1.8 x 3.3) and 1 window)
        String nameOfRoom1 = "\"Garage\"";
        double widthGarage = 3.5, lengthGarage = 6;
        double widthGate = 1.8, lengthGate = 3.3;
        byte quantityWindowsGarage = 1;
        // Kitchen 2.5x3.5 (2 windows, 14 pieces of furniture and 8 dishes)
        String nameOfRoom2 = "\"Kitchen\"";
        double widthKitchen = 2.5, lengthKitchen = 3.5;
        byte quantityWindowsKitchen = 2;
        byte quantityFurnitureKitchen = 14;
        byte quantityDishesKitchen = 8;

        printLikeHeader("Start to work with Room1: ", nameOfRoom1);
        double areaOfGate = rounding(calculateAreaOfGate(lengthGate, widthGate));
        double timeForCleanGate = areaOfGate * timeForCleanerGateOneMeter * 2;
        System.out.println("For gate with area " + areaOfGate +
                " square meters we need " + timeForCleanGate + " minutes");
        double areaOfGarage = rounding(calculateAreaOfRoom(lengthGarage, widthGarage));
        double timeForCleanFloorGarage = areaOfGarage * timeForFloorCleanerKarcher;
        System.out.println("For floor with area " + areaOfGarage +
                " square meters we need " + timeForCleanFloorGarage + " minutes");
        double timeForCleanWindowGarage = calculateTimeForWindows(quantityWindowsGarage,
                timeForCleanOneWindow);
        System.out.println("Time for " + quantityWindowsGarage + " windows is " +
                timeForCleanWindowGarage + " minutes");
        double timeForCleaningGarage = rounding(timeForCleanGate + timeForCleanFloorGarage +
                timeForCleanWindowGarage);
        printLikeTotalTime(nameOfRoom1, timeForCleaningGarage);
        printLikeHeader("Finish work with ROOM 1: ", nameOfRoom1);
        System.out.println("                                                   ");

        printLikeHeader("Start to work with Room 2: ", nameOfRoom2);
        double areaOfKitchen = rounding(calculateAreaOfRoom(lengthKitchen, widthKitchen));
        double timeForCleanFloorKitchen = areaOfKitchen *
                timeForMopCleanerOneMeter;
        System.out.println("For floor with area " + areaOfKitchen +
                " square meters we need " + rounding(timeForCleanFloorKitchen) + " minutes");
       double timeForCleanWindowsKitchen = quantityWindowsKitchen * timeForCleanOneWindow;
        System.out.println("Time for " + quantityWindowsKitchen + " windows is " +
                timeForCleanWindowsKitchen + " minutes");
        double timeForFurniture = quantityFurnitureKitchen * timeForWipeOnePiece;
        System.out.println("Time for " + quantityFurnitureKitchen + " pieces of furniture is " +
                timeForFurniture + " minutes");
        double timeForDishes = quantityDishesKitchen * timeForWashOneDish;
        System.out.println("For " + quantityDishesKitchen + " dishes we need " + timeForDishes +
                " minutes");
        double timeForCleaningKitchen = timeForCleanFloorKitchen + timeForCleanWindowsKitchen +
                timeForFurniture + timeForDishes;
        printLikeTotalTime(nameOfRoom2, timeForCleaningKitchen);
        printLikeHeader("Finish work with ROOM 2: ", nameOfRoom2);
        System.out.println("                                                   ");
double totalTime = rounding(timeForCleaningGarage + timeForCleaningKitchen);
printLikeTotalTotal(nameOfRoom1,areaOfGarage,nameOfRoom2,areaOfKitchen,totalTime);
    }

    private static double calculateAreaOfRoom(double length, double width) {
        return length * width;
    }

    private static double calculateAreaOfGate(double length, double width) {
        return length * width;
    }

    private static double calculateTimeForWindows(byte quantity, double time) {
        return quantity * time;
    }

    private static void printLikeHeader(String text, String nameOfRoom) {
        String symbols = "*".repeat(10);
        String spaces = " ".repeat(3);
        System.out.println(symbols + spaces + text + nameOfRoom + spaces + symbols);
    }

    private static void printLikeTotalTime(String nameOfRoom,
                                           double time) {
        String textDefault = "!!TOTAL TIME!! For cleaning ";
        String is = " is ";
        String minutes = " minutes";
        System.out.println(textDefault + nameOfRoom + is + time + minutes);
    }
private static void printLikeTotalTotal (String nameOfRoom1,
            double areaOfRoom1, String nameOfRoom2,double areaOfRoom2,double totalTime) {
    String text1 = "!!TOTAL_TIME!! Total time for ";
    String text2 = " with area ";
    String text3 = " and ";
    String text4 = " is ";
    String text5 = " minutes";

    System.out.println(text1 + nameOfRoom1 + text2 + areaOfRoom1 + text3 + nameOfRoom2 + text2 +
            areaOfRoom2 + text4 + totalTime+text5);


}

    private static double rounding(double value) {
        double tempResult = Math.round(value * 10) / 10.0;
        return tempResult;
    }

}
