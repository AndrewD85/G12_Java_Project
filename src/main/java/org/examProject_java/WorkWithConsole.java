package org.examProject_java;

import java.util.Scanner;



public class WorkWithConsole {
    public static String symbols = "-".repeat(15);

    public static void printToConsoleName(int i) {
        System.out.println("Enter robot_" + i + " name:");
    }

    public static String getNameFromConsole() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String input = scanner.nextLine();
            if (!input.trim().isEmpty()) {
                return input;
            }
            System.out.println("Enter robot name please");
        }
    }

    public static void firstMenu(String name) {
        System.out.println();
        System.out.println("For exit press P");
        System.out.println("A shot at the robot: " + name);
        System.out.println("Your step: press key (QWEASDZXC)");
    }

    public static char getLetterFromConsole() {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().toUpperCase();
        String allowedLetters = "QWEASDZXCP";
        while (input.trim().isEmpty() || input.length() != 1 || !Character.isLetter(input.charAt(0)) ||
                !allowedLetters.contains(input)) {
            System.out.println("Incorrect input, enter one of the allowed letters please: QWEASDZXCP");
            input = scanner.nextLine().toUpperCase();
        }
        return input.charAt(0);
    }

    public static void printEndOfRound(Robot robot1, Robot robot2) {
        System.out.println(symbols);
        System.out.println(robot1.getName() + " , " + robot1.getHealth());
        System.out.println((robot2.getName() + " , " + robot2.getHealth()));
        System.out.println(symbols);
    }

    public static void printAll(String string, Robot robot1, Robot robot2) {
        System.out.println(string);
        printEndOfRound(robot1, robot2);

    }

    public static void printEndOfGame(Robot robot1, Robot robot2) {
        System.out.println(robot1.getName() + " was killed");
        System.out.println(robot2.getName() + " - Win !!!");
        System.out.println(symbols);
        System.out.println(robot2.getName() + " , " + robot2.getHealth());
        System.out.println(symbols);
    }

}

