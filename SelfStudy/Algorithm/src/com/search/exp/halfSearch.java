package com.search.exp;

//二分查找:数组必须是有序的
public class halfSearch {
    public static void main(String[] args) {
        int[] arr = {10, 18, 23, 35, 47, 55, 68, 79, 100};
        int index = halfSearch(arr, 1000);
        System.out.println("查找的元素的索引为：" + index);
    }
    public static int halfSearch(int[] arr, int n) {
        int min = 0;
        int max = arr.length -1;
        while(true){
            if( min > max){
                return -1;
            }
            int mid = (min + max) / 2;
            if(arr[mid] > n){
                //min不变，
                max = mid - 1;
            }else if(arr[mid] < n){
                min = mid + 1;
            }else{
                return mid;
            }
        }
    }
}