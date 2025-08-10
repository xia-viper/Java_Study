package com.example.test;

import java.util.Random;
import java.util.Scanner;

public class Test5 {
    public static void main(String[] args) {
            int[] scores = getScore();
            int max = getMax(scores);
            int min = getMin(scores);
            int sum = getSum(scores);
            double avg = (sum - max - min) / (scores.length - 2);
            System.out.println("最大值：" + max);
            System.out.println("最小值：" + min);
            System.out.println("总和：" + sum);
            System.out.println("评委最终评分：" + avg);
        }
        public static int[] getScore(){
            Scanner sc = new Scanner(System.in);
            int[] scores = new int[6];
            for (int i = 0; i < scores.length;) {
                System.out.println("请输入评委打分：");
                int score = sc.nextInt();
                if(score >= 0 && score <= 100){
                    scores[i] = score;
                    //i++,保证输入过后不能继续占用数组
                    i++;
                }else{
                    System.out.println("输入格式不正确，请继续输入：");
                }
            }
            return scores;
        }
        public static int getMax(int[] arr){
            int max = arr[0];
            for (int i = 0; i < arr.length; i++) {
                if(arr[i] > max){
                    max = arr[i];
                }
            }
            return max;
        }
        public static int getMin(int[] arr){
            int min = arr[0];
            for (int i = 0; i < arr.length; i++) {
                if(arr[i] < min){
                    min = arr[i];
                }
            }
            return min;
        }
        public static int getSum(int[] arr){
            int sum = 0;
            for (int i = 0; i < arr.length; i++) {
                sum += arr[i];
            }
            return sum;
        }
}
