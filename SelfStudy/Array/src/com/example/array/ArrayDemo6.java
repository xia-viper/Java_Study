package com.example.array;

import java.util.Random;

public class ArrayDemo6 {
    public static void main(String[] args) {
        int[] arr = new int[10];
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            int num = random.nextInt(100) + 1;
            arr[i] = num;
        }
        int sum = 0;
        double avg = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
        avg = sum / arr.length;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > avg){
                count++;
            }
        }
        System.out.println("数组的和为" + sum);
        System.out.println("数组的平均值为" + avg);
        System.out.println("数组中大于平均值的个数为" + count);
    }
}
