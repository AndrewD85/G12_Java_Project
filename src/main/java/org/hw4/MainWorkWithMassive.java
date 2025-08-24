package org.hw4;

public class MainWorkWithMassive {
    public static void main(String[] args) {

        double[] testMassive = {12.2, 5.3, -3.0, 45.25, 0, 0.25, 10.4};
        double varForComparing = 5.3;
        WorkWithMassive workWithMassive = new WorkWithMassive();
workWithMassive.analyzeMassive(testMassive,varForComparing);
    }
}
