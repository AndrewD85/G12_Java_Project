package org.cw_4_classes_objects_static_non_static.rooms;

import org.cw_4_classes_objects_static_non_static.utils.PrintToConsoleCW4;

import static org.cw_4_classes_objects_static_non_static.constants.GeneralTimeConstants.*;

public class Room {
    private String nameOfRoom;
    private double width, length;

    protected int numberOfWindows, numberOfFurniture;
    private double areaOfRoom;

//     public Room() {
//
//    }


    public Room(double width, double length) {
        this.width = width;
        this.length = length;
        this.nameOfRoom = "Default room";
        this.numberOfWindows = 1;
        this.numberOfFurniture = 0;
        this.areaOfRoom = width*length;
    }

    public Room(String nameOfRoom, double width, double length, int numberOfWindows, int numberOfFurniture) {
        this.nameOfRoom = nameOfRoom;
        this.width = width;
        this.length = length;
        this.numberOfWindows = numberOfWindows;
        this.numberOfFurniture = numberOfFurniture;
        areaOfRoom = width * length;
    }

    public double getAreaOfRoom() {
        return areaOfRoom;
    }

public double timeForVacuumCleaningAndMop(){
        double tempTime = this.areaOfRoom * (TIME_FOR_VACUUM_CLEANER + TIME_FOR_MOP);
    System.out.println(nameOfRoom + ": Time for vacuum cleaning and MOP = " + tempTime);
    return tempTime;
}

public double totalTimeForCleaning () {
        double totalTime = this.numberOfWindows * TIME_FOR_CLEANING_WINDOW +
                this.numberOfFurniture * TIME_FOR_WIPE_THE_DUST +
                timeForVacuumCleaningAndMop();

    //System.out.println(nameOfRoom + ": Total time = " + totalTime);
    System.out.println(nameOfRoom + ":");
    PrintToConsoleCW4.printTotalValueLikeHeader(totalTime + "!!");

    return totalTime;
}

}
