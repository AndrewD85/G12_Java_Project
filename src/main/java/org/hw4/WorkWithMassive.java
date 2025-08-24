package org.hw4;

public class WorkWithMassive {
    public void analyzeMassive(double[] massive, double varForComparing) {
        for (int i = 0; i < massive.length; i++)
             if (massive[i] == varForComparing) {
                    System.out.println(massive[i] + " Value is equal " + varForComparing);
                } else if (massive[i] > varForComparing) {
                    System.out.println(massive[i] + " Value is more than " + varForComparing);
                } else if (massive[i] > 0 & massive[i] < varForComparing) {
                 System.out.println(massive[i] + " Value is less than " + varForComparing);
                 System.out.println(massive[i] + " знаходиться між 0 та varForComparing");
             } else
                {
                    System.out.println(massive[i] + " Value is less than " + varForComparing);
                }
            }
      }
