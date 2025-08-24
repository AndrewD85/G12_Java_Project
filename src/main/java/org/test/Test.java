package org.test;

public class Test {
    public static int getValue (int a, int b) {
        return a + b;
    }

    public static int getValue (int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

       int d = getValue(3,5, 9);
        System.out.println(d);

        int e = getValue(3,5);
        System.out.println(e);

    }


}
