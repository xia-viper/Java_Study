package com.search.exp;

public class BasicSearchDome1 {
    //基本查找:数组中是否存在我要查找的元素
    public static void main(String[] args) {
        int[]  arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        boolean b = basicSearch(arr, 7);
        System.out.println("查找的结果为：" + b);
    }
    public static boolean basicSearch(int[] arr, int n){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == n) {
                return true;
            }
        }
        return false;
    }
}
