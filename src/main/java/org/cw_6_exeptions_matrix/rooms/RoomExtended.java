package org.cw_6_exeptions_matrix.rooms;

import org.cw_4_classes_objects_static_non_static.rooms.Room;

public class RoomExtended extends Room {
    public RoomExtended(double width, double length) {
        super(width, length);
    }

    public RoomExtended(String nameOfRoom, double width, double length, int numberOfWindows, int numberOfFurniture) {
        super(nameOfRoom, width, length, numberOfWindows, numberOfFurniture);
    }

    public int dividingWindowsByPerson(Integer numberOfPerson) {
        System.out.println("Number of person is " + numberOfPerson);
        try {
            int numberOfWindowsByPerson = this.numberOfWindows / numberOfPerson;
            System.out.println("Number of windows for person is " + numberOfWindowsByPerson);
            return numberOfWindowsByPerson;
        } catch (ArithmeticException e) {
            System.out.println("Error: number of person cannot be " + numberOfPerson);
            return -2;
        }

        catch (Exception e) {
            System.out.println("Error: " + e);
            return -3;
        } finally {
            System.out.println("------ Block finally ------");
        }
    }
}

