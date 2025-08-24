package org.examProject_java;

public class MainClassRobot {
    public static void main(String[] args) {
        boolean exitGame = false;
        String message = "Key does no damage";
        Robot[] robots = new Robot[2];
        for (int i = 1; i < 3; i++) {
            WorkWithConsole.printToConsoleName(i);
            robots[i - 1] = new Robot(WorkWithConsole.getNameFromConsole());
        }

        System.out.println(robots[0].getActiveLetters());
        System.out.println(robots[1].getActiveLetters());

        while ((robots[0].getHealth() > 0) && (robots[1].getHealth() > 0)) {
            for (int i = 0; i < 2; i++) {
                WorkWithConsole.firstMenu(robots[i].getName());
                char inputLetter = WorkWithConsole.getLetterFromConsole();

                if (inputLetter == 'P') {
                    WorkWithConsole.printAll(message, robots[0], robots[1]);
                    exitGame = true;
                    break;
                } else {
                    Robot.analiseDamageHealth(robots[i],inputLetter,message);
                }

                if (robots[0].getHealth() <= 0 || robots[1].getHealth() <= 0) {
                    break;
                }
            }

            if (exitGame) {
                break;
            }
            if (robots[0].getHealth() > 0 && robots[1].getHealth() > 0) {
                WorkWithConsole.printEndOfRound(robots[0], robots[1]);
            }
        }
        if(!exitGame)
                if (robots[0].getHealth() <= 0) {
                    WorkWithConsole.printEndOfGame(robots[0], robots[1]);
                } else WorkWithConsole.printEndOfGame(robots[1], robots[0]);


        }
    }















