package com.Map.exp;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapTest1 {
    public static void main(String[] args) {
        HashMap<Student, String> hm = new HashMap<Student, String>();
        //核心：HashMap的键如果存储的是自定义对象，需要重写hashCode和equals方法
        Student s1 = new Student("张三",23);
        Student s2 = new Student("李四",18);
        Student s3 = new Student("王五",26);
        Student s4 = new Student("张三",23);
        hm.put(s1,"北京");
        hm.put(s2,"上海");
        hm.put(s3,"安徽");
        hm.put(s4,"北京"); //会被覆盖

        //遍历集合
        //键找值
        System.out.println("增强for遍历------------------");
        Set<Student> key = hm.keySet();
        for (Student keys : key) {
            String value = hm.get(keys);
            System.out.println(keys + "=" + value);
        }

        //键值对
        System.out.println("键值对遍历------------------");
        Set<Map.Entry<Student,String>> entries = hm.entrySet();
        for (Map.Entry<Student, String> entry : entries) {
            Student key2 = entry.getKey();
            String value2 = entry.getValue();
            System.out.println(key2 + "=" + value2);
        }

        //lambda表达式
        System.out.println("lambda表达式遍历------------------");
        entries.forEach(entry -> {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        });

        }
    }

