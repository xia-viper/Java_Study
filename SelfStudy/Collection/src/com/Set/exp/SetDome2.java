package com.Set.exp;

public class SetDome2 {
    public static void main(String[] args) {
        Student s1 = new Student("张三",18);
        Student s2 = new Student("张三",18);

        //hashCode方法
        //如果没有重写hashCode()方法，默认调用Object类的hashCode()方法1
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        //重写之后，属性值相同，hashCode值也相同
        System.out.println(s1.equals(s2));
    }
}
