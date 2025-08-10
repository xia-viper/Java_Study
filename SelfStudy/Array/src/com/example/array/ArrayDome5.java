package com.example.array;

public class ArrayDome5 {
    public static void main(String[] args) {
        int[]arr = {33, 2, 22, 44, 55};
        int max = arr[0];
        int min = arr[0];
        //求数组的最值
        //max\min一定要是数组的值
        //循环的开始条件可以为1，减少一次比较
        for (int i = 1; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println("数组的最大值为" + max);
        System.out.println("数组的最小值为" + min);
    }
}
