package org.hw3;

public class MainCalculating {
    public static void main(String[] args) {
        Calculator calculatorMnognyk2 = new Calculator();
        int result_1 = calculatorMnognyk2.sum(3, 5);
        double result_2 = calculatorMnognyk2.subtraction(20.0, 5);
        result_2 = calculatorMnognyk2.multiplication(2, 3);
        double result_3 = calculatorMnognyk2.division(30, 3);

        Calculator calculatorMnognyk5 = new Calculator(5);
        int result_4 = calculatorMnognyk5.sum(3, 5);
        double result_5 = calculatorMnognyk5.subtraction(20.0, 5);
        result_5 = calculatorMnognyk5.multiplication(2, 3);
        double result_6 = calculatorMnognyk5.division(30, 3);
        String result_string_7 = calculatorMnognyk5.sum("_Test", "_row");

        Calculator calculatorMnognyk1 = new Calculator(1);
        int result_8 = calculatorMnognyk1.sum(3, 5);
        String result_string_9 = calculatorMnognyk1.sum("_Test", "_row");

        System.out.println("Результат виконання всіх арифметичних дій: " + (result_1 + 30.0 + result_2  + result_3 + result_4 +
                75.0 + result_5 + result_6 + result_8));
    }
}
