package org.cw_5_massive_loop_if;

public class MainClassMassive {
    public static void main(String[] args) {
        int[] massiveInt = {2, 5, 3, 7, 9};
        int valueForCompaling = 5;
        for (int index = 0; index < massiveInt.length; index++) {
            if (massiveInt[index] < valueForCompaling) {
                System.out.println(massiveInt[index] + " is less than " + valueForCompaling);
            } else if (massiveInt[index] == valueForCompaling) {
                System.out.println(massiveInt[index] + " is equals to " + valueForCompaling);
            } else {
                System.out.println(massiveInt[index] + " is more than " + valueForCompaling);
            }

        }

        //  if ((massive[i]>0) & (massive[i]<5)) -> and
//  if (0 < massive[i] < 5) not used
//  if ((massive[i]>0) | (massive[i]<5)) -> or
// true | true -> true // or
// false | true -> true
// true | false -> true
// false | false -> false
// true & true -> true // and
// false & true -> false
// true & false -> false
// false & false -> false
// 5 == 6  -> false
// 5 == 5  -> true
// 5 >= 4   -> true
// !true -> false   // !(5==5)  massive[i]!=0   !(massive[i]==0)
// !false -> true

        String[] massiveString = new String[15];
//        massiveString[0] = "test_1";
//        massiveString[1] = "test_2";

        for (int i = 0; i < massiveString.length; i++) {
            massiveString[i] = "test_" + (i + 1);
            if (i != massiveString.length - 1) {
                System.out.print(massiveString[i] + ", ");
            } else {
                System.out.println(massiveString[i] + ". ");
            }
        }
        System.out.println();
        System.out.println("------");
    }
}


