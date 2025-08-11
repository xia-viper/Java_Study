package com.example.inter;

public class Test {
    public static void main(String[] args) {
        System.out.println(Inter.a);

        InterImp interImp = new InterImp();
        interImp.method();
    }
}
