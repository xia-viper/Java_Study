package com.example.methods;

public class MethodDome10 {
    //查找数组中是否包含某个元素
    public static void main(String[] args) {
        int[] arr = {100, 25, 45, 62, 23, 47};
        boolean flag = contains(arr, 23);
        System.out.println(flag);
        flag = contains(arr, 700);
        System.out.println(flag);
    }
    public static boolean contains(int[] arr, int key){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == key){
                return true;
            }
        }
        return false;
    }
}
