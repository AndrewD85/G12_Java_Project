package org.hw3;

public class Calculator {
    private int mnognyk;
    private String formulaSum;
    private String formulaSubtraction;
    private String formulaMultiplication;
    private String formulaDivision;

    public Calculator() {
        mnognyk = 2;
    }

    public Calculator(int mnognyk) {
        this.mnognyk = mnognyk;
    }

    public int sum(int number1, int number2) {
        formulaSum = "(" + number1 + " + " + number2 + ")" + " * " + mnognyk;
        int result = (number1 + number2) * mnognyk;
        PrintToConsole.printResult(formulaSum, result);
        return result;
    }

    public String sum(String string1, String string2) {
        String result = (string1 + string2).repeat(mnognyk);
        System.out.println(result);
        return result;
    }

    public double subtraction(double number1, int number2) {
        formulaSubtraction = "(" + number1 + " - " + number2 + ")" + " * " + mnognyk;
        double result = (number1 - number2) * mnognyk;
        PrintToConsole.printResult(formulaSubtraction, result);
        return result;
    }

    public double multiplication(double number1, double number2) {
        formulaMultiplication = "(" + number1 + " * " + number2 + ")" + " * " + mnognyk;
        double result = (number1 * number2) * mnognyk;
        PrintToConsole.printResult(formulaMultiplication, result);
        return result;
    }

    public double division(double number1, double number2) {
        formulaDivision = "(" + number1 + " / " + number2 + ")" + " * " + mnognyk;
        double result = (number1 / number2) * mnognyk;
        PrintToConsole.printResult(formulaDivision, result);
        return result;
    }
}