package com.Map.exp;

import java.util.LinkedHashMap;

//LinkedHashMap:保证存和取的顺序一致
public class LinkedHashMapDome1 {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> hm = new LinkedHashMap<>();
        hm.put("c",1);
        hm.put("b",2);
        hm.put("a",3);
        hm.put("d",4);

        System.out.println(hm);
    }
}
