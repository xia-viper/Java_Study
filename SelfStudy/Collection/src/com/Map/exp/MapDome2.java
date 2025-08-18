package com.Map.exp;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapDome2 {
    public static void main(String[] args) {
        //创建Map集合
        Map<String,String> m = new HashMap<>();
        m.put("GG-bond","菲菲");
        m.put("郭靖","黄蓉");
        m.put("杨过","小龙女");

        //键找值
        //获取所有的键:把这些值放到一个单列集合中
        Set<String> keys =  m.keySet();
        //遍历键的集合 增强for
        System.out.println("增强for遍历");
        for (String key : keys) {
            System.out.println(key);
            String values =  m.get(key);
            System.out.println(key + "=" + values);
        }

        //迭代器
        System.out.println("迭代器遍历");
        Iterator<String> it = keys.iterator();
        while (it.hasNext()) {
            String key = it.next();
            System.out.println(key + "=" + m.get(key));
        }

        //lambda表达式
        System.out.println("lambda表达式遍历");
        keys.forEach(key -> {
            System.out.println(key + "=" + m.get(key));
        });

    }
}
