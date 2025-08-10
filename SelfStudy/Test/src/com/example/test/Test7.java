package com.example.test;

import java.util.Scanner;

public class Test7 {
    public static void main(String[] args) {
        int[] code = getCode();
        code = getMod10(code);
        code = getRemove5(code);
        String code2 = getCode(code);
        System.out.println("解密后的密码为："+code2);
    }
    public static int[] getCode(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入加密后密码：");
        int code = sc.nextInt();
        int code2 = code;
        int count = 0;
        while(code!=0){
            code = code / 10;
            count++;
        }

        int[] arr2 = new int[count];
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = code2 % 10;
            code2 = code2 / 10;
        }
        return arr2;
    }
    public static int[] getMod10(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] >=0 && arr[i] <= 4){
                arr[i] = arr[i] + 10;
            }
        }
        return arr;
    }
    public static int[] getRemove5(int[] arr){
        for(int i = 0; i < arr.length; i++){
            arr[i] = arr[i] - 5;
        }
        return arr;
    }
    public static String getCode(int[] arr){
        String result = "";
        for (int i = 0; i < arr.length; i++) {
            result += arr[i];
        }
        return result;
    }
}
