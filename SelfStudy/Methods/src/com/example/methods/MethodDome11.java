package com.example.methods;

public class MethodDome11 {
    //数组的截取
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] arr1 = cope(arr, 2, 4);
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

    }
    public static int[] cope(int[] arr, int from, int to){
        int newarr[] = new int[to - from];
        int index = 0;
        for(int i = from; i < to; i++){
            newarr[index]  = arr[i];
            index++;
        }
        return newarr;
    }
}
