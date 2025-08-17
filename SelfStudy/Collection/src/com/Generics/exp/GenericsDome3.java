package com.Generics.exp;

import java.util.ArrayList;

public class GenericsDome3 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        ListUtil.addAll(list,"hello","world","java");
        System.out.println(list);

        ArrayList<Integer> list2 = new ArrayList<>();
        ListUtil.addAll(list2,1,2,3);
        System.out.println(list2);
    }
}
