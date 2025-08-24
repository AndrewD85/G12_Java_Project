package org.cw_4_classes_objects_static_non_static;

import org.cw_4_classes_objects_static_non_static.constants.GeneralTimeConstants;
import org.cw_4_classes_objects_static_non_static.rooms.Room;
import org.cw_4_classes_objects_static_non_static.utils.PrintToConsoleCW4;

public class CalculationCleaningTime {
    public static void main(String[] args) {
        System.out.println(GeneralTimeConstants.TIME_FOR_CLEANING_WINDOW);

 Room livingRoom = new Room("Living room", 2.5, 3.5, 2, 3);
        System.out.println(livingRoom.getAreaOfRoom());

        Room bedRoom = new Room ("Bed room", 3, 5.6, 4, 15);
        System.out.println(bedRoom.getAreaOfRoom());

       Room defRoom = new Room (2, 3);
        System.out.println(defRoom.getAreaOfRoom());

        livingRoom.timeForVacuumCleaningAndMop();
        livingRoom.totalTimeForCleaning();

        bedRoom.totalTimeForCleaning();

        defRoom.totalTimeForCleaning();

        //PrintToConsoleCW4.printToConsoleCW4();


    }

}
