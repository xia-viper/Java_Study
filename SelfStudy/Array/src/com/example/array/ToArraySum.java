package com.example.array;

public class ToArraySum {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,4,5};
        int sum = 0;
        double average = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        average = sum / arr.length;
        System.out.println(sum);
        System.out.println(average);
    }
}
