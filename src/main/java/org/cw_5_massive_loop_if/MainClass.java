package org.cw_5_massive_loop_if;

import org.cw_4_classes_objects_static_non_static.rooms.Room;
import org.cw_4_classes_objects_static_non_static.utils.PrintToConsoleCW4;

public class MainClass {
    /*      1.1 Calculate time for TimeForVacuumCleanerAndMop and total time for cleaning
               one 'Living room' room 3.4x4.6
                 (2 pieces of furniture and 1 window )
       1.2 Calculate time for TimeForVacuumCleanerAndMop, timeWindows, timeWindows and total time for cleaning
               one 'Children room' room 2.5x3.5
                 (1 piece of furniture and 2 windows)
            change number of furniture to 10 and calculatingTotalTimeForCleaning
       1.3 Calculate time for TimeForVacuumCleanerAndMop and total time for cleaning
               one 'Cabinet' room 2x3
                 (1 piece of furniture and 2 windows)
       1.4 Calculate time for TimeForVacuumCleanerAndMop and total time for cleaning
               one 'Bathroom' room 1.5x2
                 (1 piece of furniture and 1 windows)

       2.1 Calculate total area of rooms
       2.2 Calculate total time for cleaning all rooms
*/
    public static void main(String[] args) {
        String message = "Start working with ";
        PrintToConsoleCW4.printToConsoleCW4(message + "Living room");
        Room livingRoom = new Room("Living room", 3.4, 4.6, 1, 2);
        livingRoom.totalTimeForCleaning();
        System.out.println();

        PrintToConsoleCW4.printToConsoleCW4(message + "Children room");
        Room childrenRoom = new Room("Children room", 2.5, 3.5, 2, 1);
        childrenRoom.totalTimeForCleaning();
        System.out.println();

        PrintToConsoleCW4.printToConsoleCW4(message + "Cabinet");
        Room cabinet = new Room("Cabinet", 2, 3, 2, 1);
        cabinet.totalTimeForCleaning();
        System.out.println();

        PrintToConsoleCW4.printToConsoleCW4(message + "Bathroom");
        Room bathroom = new Room("Bathroom", 1.5, 2, 1, 1);
        bathroom.totalTimeForCleaning();

        PrintToConsoleCW4.printTotalValueLikeHeader(
                livingRoom.totalTimeForCleaning() + childrenRoom.totalTimeForCleaning() +
                        cabinet.totalTimeForCleaning() + bathroom.totalTimeForCleaning() +
                " minutes"
        );

        Room[] massiveRooms = {livingRoom,childrenRoom,cabinet,bathroom};
        System.out.println("Children Room area = " + massiveRooms[1].getAreaOfRoom());
        System.out.println(massiveRooms.length);

        double totalTime = 0;
//        totalTime = totalTime + massiveRooms[0].totalTimeForCleaning();
//        totalTime = totalTime + massiveRooms[1].totalTimeForCleaning();
//        totalTime = totalTime + massiveRooms[2].totalTimeForCleaning();
//        totalTime = totalTime + massiveRooms[3].totalTimeForCleaning();

        for (int i = 0; i < massiveRooms.length; i++) {
            totalTime = totalTime + massiveRooms[i].totalTimeForCleaning();
        }

        PrintToConsoleCW4.printToConsoleCW4("Total time = " + totalTime);

        int value = 6;

        for (int i = 0; i < massiveRooms.length; i++) {
            if((massiveRooms[i].getAreaOfRoom()>0) & (massiveRooms[i].getAreaOfRoom() < value)) {
                System.out.println("Area is " + massiveRooms[i].getAreaOfRoom() +
                        " this is regular room");
            } else if (massiveRooms[i].getAreaOfRoom() == value) {
                System.out.println("Area is " + massiveRooms[i].getAreaOfRoom() + " this is the best room");
            }  else {
                    System.out.println(("Area is ") + massiveRooms[i].getAreaOfRoom() + " this is Big room");

            }

                }
    }
}
