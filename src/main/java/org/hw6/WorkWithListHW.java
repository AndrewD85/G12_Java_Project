package org.hw6;

import java.util.ArrayList;

public class WorkWithListHW {
    Integer findMaxValue(ArrayList<Integer> arrayList) {
        Integer maxValue = arrayList.get(0);
        for (Integer element : arrayList) {
            if (element > maxValue) {
                maxValue = element;
            }
        }
        System.out.println(maxValue);
        return maxValue;
    }

    ArrayList<Integer> listReverse(ArrayList<Integer> arrayList) {
        Integer tempElement;
        for (int i = 0; i < arrayList.size()/2; i++) {
            tempElement = arrayList.get(i);
          arrayList.set(i, arrayList.get(arrayList.size() - 1 - i));
         arrayList.set((arrayList.size() - 1 - i),tempElement);

        }
        System.out.println(arrayList);
        System.out.println(arrayList.size()/2);
        return arrayList;
    }
}
