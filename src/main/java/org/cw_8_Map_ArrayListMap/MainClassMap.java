package org.cw_8_Map_ArrayListMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MainClassMap {
    //    | login | pass | pass1 |
//    | test  | 123  | 235   |
    public static void main(String[] args) {
        Map<String, String> ourMap = new HashMap<>();
        System.out.println(ourMap);
        ourMap.put("login", "test");
        ourMap.put("pass", "123");
        System.out.println(ourMap);
        ourMap.put("pass1", "235");
        System.out.println(ourMap);
        System.out.println("Size = " + ourMap.size() );
        System.out.println(ourMap.get("pass"));

        ourMap.put("pass", "345");
        System.out.println(ourMap);

        System.out.println(ourMap.get("Pass"));

        ourMap.remove("pass1");
        System.out.println(ourMap);
        //    | login | pass | pass1 |
        //    | test  | 123  | 235   |
        //    | login | pass | pass1 |
        //    | test1 | 678  | 765   |
        ArrayList<Map<String,String>> listMap = new ArrayList<>();
        listMap.add(new HashMap<>());
        listMap.get(0).put("login", "test");
        listMap.get(0).put("pass", "123");
        listMap.get(0).put("pass1", "235");

        listMap.add(new HashMap<>());
        listMap.get(1).put("login","test1");
        listMap.get(1).put("pass", "678");
        listMap.get(1).put("pass1", "675");

        System.out.println(listMap);
        System.out.println(listMap.get(1));
        System.out.println(listMap.get(1).get("pass"));
    }
}
