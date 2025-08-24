package org.cw_6_exeptions_matrix;

import org.cw_6_exeptions_matrix.rooms.RoomExtended;

public class MainClassExeption {
    public static void main(String[] args) {
        RoomExtended roomExtended = new RoomExtended("New room", 4, 5, 4, 4);
        roomExtended.totalTimeForCleaning();

        roomExtended.dividingWindowsByPerson(null);
        roomExtended.dividingWindowsByPerson(0);
        roomExtended.dividingWindowsByPerson(2);

        System.out.println("---the end ---");

    }
}
