package com.math.exp;

public class isPrime {
    public static void main(String[] args) {
        System.out.println(isPrime(101));
    }
    //判断是否是质数
    public static boolean isPrime(int n){
        //统计比较次数
        int count = 0;
        for(int i = 2; i <= Math.sqrt(n); i++){
            count++;
            if(n % i ==0){
                return false;
            }
        }
        System.out.println(count);
        return true;
    }
}
