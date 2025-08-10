package com.example.array;

public class ArrayDome2 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        System.out.println(arr[2]);
        System.out.println(arr.length);
        //数组的遍历，数组名.length直接获取数组长度
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
