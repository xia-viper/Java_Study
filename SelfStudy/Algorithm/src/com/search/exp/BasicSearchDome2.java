package com.search.exp;

public class BasicSearchDome2 {
    //基本查找:数组中元素的索引，不考虑重复元素
    public static void main(String[] args) {
        int[] arr = {12, 87, 100, 89, 75, 49, 5};
        int index = basicSearch(arr, 89);
        System.out.println("查找的元素的索引为：" + index);
    }
    public static int basicSearch(int[] arr, int index){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == index) {
                return i;
            }
        }
        return -1;
    }
}
