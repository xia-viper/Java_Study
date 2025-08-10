package com.example.methods;

public class MethodDome9 {
    public static void main(String[] args) {
        int[] arr = {1, 56, 23,46, 94};
        int max = getMax(arr);
        System.out.println(max);
    }
    public static int getMax(int[] arr){
        int max = arr[0];
        for(int i = 1; i <arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
