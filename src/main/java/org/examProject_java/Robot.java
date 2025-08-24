package org.examProject_java;

import java.util.Random;

public class Robot {
    private int health = 100;
    private final String name;
    private final String activeLetters;
    private String alphabet = "QWEASDZXC";
    private String initialActiveLetters;


    public Robot(String name) {
        this.name = name;
        this.alphabet = "QWEASDZXC";
        this.activeLetters = generateActiveLetters();
        this.initialActiveLetters = getActiveLetters();
    }


    private char getRandomKey() {
        int randIdx = new Random().nextInt(alphabet.length());
        char randChar = alphabet.charAt(randIdx);
        alphabet = alphabet.replace(String.valueOf(randChar), "");
        return randChar;
    }

    private String generateActiveLetters() {
        String activeLetters = "";
        for (int i = 1; i < 6; i++) {
            activeLetters = activeLetters + getRandomKey();
        }
        return activeLetters;
    }

    public String getActiveLetters() {
        return activeLetters;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setInitialActiveLetters(String initialActiveLetters) {
        this.initialActiveLetters = initialActiveLetters;
    }

    public String getInitialActiveLetters() {
        return initialActiveLetters;
    }

    public static void analiseDamageHealth(Robot robot, char inputLetter, String message) {

        if (!robot.getActiveLetters().contains(String.valueOf(inputLetter))) {
            System.out.println(message);
        } else if (!robot.getInitialActiveLetters().contains(String.valueOf(inputLetter))) {
            System.out.println(inputLetter + " - Key is not active");
        } else if

        (robot.getActiveLetters().contains(String.valueOf(inputLetter)) &&
                        robot.getInitialActiveLetters().contains(String.valueOf(inputLetter))) {
            robot.setHealth(robot.getHealth() - 20);
            robot.setInitialActiveLetters((robot.getInitialActiveLetters().replaceFirst
                    (String.valueOf(inputLetter), "")));
            System.out.println("Good shot! The health of " + robot.getName() + " decreased for -20");
        }
    }
}

