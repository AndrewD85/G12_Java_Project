package org.cw_7_List_ArrayList;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainClassList {
    public static void main(String[] args) {
        ArrayList<String> ourList = new ArrayList<>();
        System.out.println(ourList);
        ourList.add("elem0");
        System.out.println(ourList);

        ourList.add("elem1");
        ourList.add("");
        System.out.println(ourList);
        ourList.add("elem4");
        System.out.println(ourList);
        System.out.println("Number of elements = " + ourList.size());
        System.out.println("Element = '" + ourList.get(2) + "'");
ourList.add(0,"elem10");
ourList.set(4,"ElemNew3");
        System.out.println(ourList);
       // ourList.set(5, ourList.get(5) + "1");
        System.out.println(ourList);

        ourList.remove(0);
        System.out.println("-".repeat(30));



        for (int i = 0; i < ourList.size(); i++) {
            System.out.println(i + 1 + ". " + ourList.get(i));

        }
        System.out.println("-".repeat(20));
        //iter
        for (String element: ourList) {
            System.out.println(element);
        }
        System.out.println("-".repeat(20));

        ArrayList<Integer> listOfInteger = new ArrayList<>();
        listOfInteger.add(22);
        listOfInteger.add(11);
        listOfInteger.add(66);
        listOfInteger.add(44);
        System.out.println(listOfInteger);

        System.out.println("Min = " + Collections.min(listOfInteger));
//        Collections.sort(listOfInteger);
//        System.out.println(listOfInteger);

        Collections.reverse(listOfInteger);
        System.out.println(listOfInteger);

        Collections.shuffle(listOfInteger);  //перемешивает произвольно
        System.out.println(listOfInteger);

        List generalList;

        generalList = ourList;
        System.out.println("Size of list =" + generalList.size());
        generalList = listOfInteger;
        System.out.println("Size = " + generalList.size());
    }
}
