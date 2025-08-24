package org.hw4;

import org.hw3.PrintToConsole;

public class CalculatorHW4 {
    private int mnognyk;
    private String formulaSum;
    private String formulaSubtraction;
    private String formulaMultiplication;
    private String formulaDivision;

    public CalculatorHW4() {
        mnognyk = 2;
    }

    public CalculatorHW4(int mnognyk) {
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

    public int division(int number1, Integer number2) {
        formulaDivision = "(" + number1 + " / " + number2 + ")" + " * " + mnognyk;
        try {
        int result = (number1 / number2) * mnognyk;
        PrintToConsole.printResult(formulaDivision, result);
        return result;
        } catch (ArithmeticException e) {
            System.out.println("Арифметична помилка");
            return 88888;
        } catch (Exception e){
            System.out.println("Сталася помилка: " + e);
            return 99999;
        }
    }

    public double division(double number1, Double number2) {
        formulaDivision = "(" + number1 + " / " + number2 + ")" + " * " + mnognyk;
        try {
        double result = (number1 / number2) * mnognyk;
        PrintToConsole.printResult(formulaDivision, result);
        return result;
        } catch (ArithmeticException e) {
            System.out.println("Арифметична помилка");
            return 88888;
        } catch (Exception e){
            System.out.println("Сталася помилка: " + e);
            return 99999;
        }
    }

}
