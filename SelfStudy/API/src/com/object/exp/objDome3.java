package com.object.exp;

public class objDome3 {
    public static void main(String[] args) {
        String s = "abc";
        StringBuilder sb =new StringBuilder("abc");
        System.out.println(s.equals(sb));
        //因为equals方法是s调用的，s是字符串
        //所以equals眼看String类的
        //先判断参数是不是字符串，
        //如果不是字符串，直接返回false
        //如果是字符串，再判断字符串的内容是否相等

        //同理
        System.out.println(sb.equals(s));
        //因为equals方法是sb调用的，sb是StringBuilder类的对象
        //所以equals方法先判断参数是不是StringBuilder类的对象
        //如果不是，直接返回false
        //如果是，再判断字符串的内容是否相等
    }
}
