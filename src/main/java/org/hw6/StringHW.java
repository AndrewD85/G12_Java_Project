package org.hw6;

public class StringHW {
    public static void main(String[] args) {

        String testHwString = " Test_.  String, Test1 ,  Part2  ";
        String testHwString1 = testHwString.trim().replaceAll("[_.,]", "");
        System.out.println(testHwString1);
        System.out.println("Length = " + testHwString1.length());

        String testHwString2 = testHwString.substring(9,21).replace(",",";").toUpperCase();
        System.out.println(testHwString2);

        String [] testHwString3 = testHwString.split(",");
        for (String part : testHwString3) {
           String partNew = part.replace(" ", "");
            if (partNew.charAt(0) == 't' || partNew.charAt(0) == 'T') {
                System.out.println("Перший символ " + partNew.charAt(0) + " у елементі " + partNew);
            } else {
                System.out.println("Перший не порожній символ " + partNew.charAt(0));
            }
        }

        String testHwString4 = testHwString.replaceFirst("s", "y");
        System.out.println(testHwString4);
    }
}

