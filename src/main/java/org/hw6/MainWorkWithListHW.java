package org.hw6;

import java.util.ArrayList;

public class MainWorkWithListHW {
    public static void main(String[] args) {
        WorkWithListHW workWithList = new WorkWithListHW();
        ArrayList<Integer> myArrayList = new ArrayList<>();
        myArrayList.add(157);
        myArrayList.add(0);
        myArrayList.add(22);
        myArrayList.add(1001);
        myArrayList.add(7);
        myArrayList.add(10000);
        System.out.println(myArrayList);
        workWithList.findMaxValue(myArrayList);
        workWithList.listReverse(myArrayList);
    }

}
