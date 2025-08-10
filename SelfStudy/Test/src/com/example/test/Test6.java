package com.example.test;

import java.util.Scanner;

//数字加密
public class Test6 {
    public static void main(String[] args) {
        int[] arr = getNum();
        arr = getAdd5(arr);
        arr = getMod10(arr);
//        arr = Swap(arr);
        String code = getCode(arr);
        System.out.println("加密后的密码为："+code);
    }
    public static int[] getNum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入密码");
        int code = sc.nextInt();
        int code2 = code;
        int coount = 0;
        while(code!=0){
            code = code / 10;
            coount++;
        }
        int[] arr = new int[coount];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = code2 % 10;
            code2 = code2 / 10;
        }
        return arr;
    }
    public static int[] getAdd5(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] + 5;
        }
        return arr;
    }
    public static int[] getMod10(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] % 10;
        }
        return arr;
    }
//    public static int[] Swap(int[] arr){
//        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
//            int temp = arr[i];
//            arr[i] = arr[j];
//            arr[j] = temp;
//        }
//        return arr;
//    }
    public static String getCode(int[] arr){
        String result = "";
        for (int i = 0; i < arr.length; i++) {
            result += arr[i];
        }
        return result;
    }
}
