package com.sort;

//递归：就是在方法中自己调用自己
public class DiguiDome1 {
    public static void main(String[] args) {
        int n = 5;
        int result = factorialRecursion(n);
        System.out.println(result);
    }

    public static int factorialRecursion(int n){
        if(n == 1){
            return 1;
        }
        return factorialRecursion(n-1) * n;
    }
}
