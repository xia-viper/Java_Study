package com.search.exp;

import java.util.ArrayList;

public class BasicSearchDome3 {
    //基本查找:数组中元素的索引,考虑重复元素
    public static void main(String[] args) {
        int[] arr = {81, 81, 56, 7, 10, 99, 81, 100, 45, 47};
        ArrayList<Integer> list = basicSearch(arr, 81);
        System.out.println("查找的元素的索引为：" + list);
    }

    public static ArrayList<Integer> basicSearch(int[] arr, int index) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == index) {
                list.add(i);
            }
        }
        return list;
    }
}