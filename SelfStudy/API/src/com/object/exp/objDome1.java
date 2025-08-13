package com.object.exp;


public class objDome1 {
    public static void main(String[] args) {
        Object obj = new Object();
        String str1 = obj.toString();
        System.out.println(str1); //java.lang.Object@1b6d3586

        Student stu = new Student();
        String str2 = stu.toString();
        System.out.println(str2); //com.example.opi.Student@1b6d3586
    }
}
