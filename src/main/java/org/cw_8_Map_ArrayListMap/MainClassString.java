package org.cw_8_Map_ArrayListMap;

public class MainClassString {
    public static void main(String[] args) {
        String testString = "  \\Test \"String\". ";
        System.out.println("'" + testString + "'");
        System.out.println("'" + testString.trim() + "'");
        System.out.println("'" + testString + "'");

        String testString2 = new String("  \\Test \"String\". ");
        if (testString == testString2) {// == => work with link to object
            System.out.println("String are equals");
        } else {
            System.out.println("Strings are different");
        }
        if (testString.equals(testString2)) {// == => work with link to object
            System.out.println("String are equals");
        } else {
            System.out.println("Strings are different");
        }

    String testString3 = "  \\Test \"String\". ";
        if(testString ==testString3)

    {// == => work with link to object
        System.out.println("String are equals");
    } else

    {
        System.out.println("Strings are different");
    }
        System.out.println("Test".equals("test"));
        System.out.println("Test".equalsIgnoreCase("test"));

        System.out.println("TeSt".toLowerCase()); //test
        System.out.println("TEst".toUpperCase());  //TEST

        System.out.println("Test".toLowerCase().equals("TeSt".toLowerCase())); //true

        String [] arrayString = "Test test1 test2".split(" ");
        System.out.println(arrayString.length);
        System.out.println(arrayString[1]);

        System.out.println("TestTest".replace("s","SS"));

        String var = " Test test1 test2    ";
        System.out.println(var.trim().toLowerCase().replace("t","TT"));


       }
}
