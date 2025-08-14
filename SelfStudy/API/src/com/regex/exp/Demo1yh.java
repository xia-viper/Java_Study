package com.regex.exp;

public class Demo1yh {
    public static void main(String[] args) {
        String qq = "860880496";
        qq.matches("[1-9]\\d{5,19}");
        System.out.println(qq.matches("[1-9]\\d{5,19}"));
    }
}
