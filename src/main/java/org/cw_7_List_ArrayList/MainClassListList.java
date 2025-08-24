package org.cw_7_List_ArrayList;

import java.util.ArrayList;

public class MainClassListList {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> ourListList = new ArrayList<>();
        System.out.println(ourListList);
        ourListList.add(new ArrayList<>());
        System.out.println(ourListList);
        ourListList.get(0).add("test00");
        System.out.println(ourListList);
        ourListList.get(0).add("test01");
        System.out.println(ourListList);
        ourListList.add(new ArrayList<>());
        ourListList.add(new ArrayList<>());
        ourListList.get(2).add("test20");
        System.out.println(ourListList);

        System.out.println("*".repeat(30));

        System.out.println("Number of elements = " + ourListList.size());
        System.out.println("Number of elements in row 0 = " + ourListList.get(0).size());
        System.out.println("Element 01 = " + ourListList.get(0).get(1));

        System.out.println("*".repeat(30));

        ourListList.remove(1);
        ourListList.get(0).remove(1);
        System.out.println(ourListList);

        System.out.println("------New List ------");
        ArrayList<String> newList = new ArrayList<>();
        newList.add("New_elem_1");
        newList.add("New_elem_2");
        System.out.println(newList);
        ourListList.add(newList);
        System.out.println(ourListList);

        newList.add("New_elem_3");
        System.out.println(newList);
        System.out.println(ourListList);

        ourListList.add(new ArrayList<>());
        ourListList.get(3).addAll(newList);
        System.out.println(ourListList);

        newList.add("New_elem_4");
        System.out.println(newList);
        System.out.println(ourListList);
    }
}


