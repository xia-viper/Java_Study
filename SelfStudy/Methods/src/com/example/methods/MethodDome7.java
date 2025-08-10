package com.example.methods;

public class MethodDome7 {
    public static void compare(byte a, byte b) {
        System.out.println(a == b);
    }
    public static void compare(short a, short b) {
        System.out.println(a == b);
    }
    public static void compare(int a, int b) {
        System.out.println(a == b);
    }
    public static void compare(long a, long b) {
        System.out.println(a == b);
    }

    public static void main(String[] args) {
        compare((byte) 10, (byte) 10);
        compare((short) 15, (short) 10);
        compare(100, 10);
        compare(10L, 10L);
    }
}
