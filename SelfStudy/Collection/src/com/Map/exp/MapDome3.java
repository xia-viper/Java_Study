package com.Map.exp;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapDome3 {
    public static void main(String[] args) {

        Map<String,String> m = new HashMap<>();
        m.put("GG-bond","菲菲");
        m.put("郭靖","黄蓉");
        m.put("杨过","小龙女");

        //键值对遍历
         Set<Map.Entry<String,String>> set = m.entrySet();

        System.out.println("-----------增强for遍历--------");
        for (Map.Entry<String, String> entry : set) {
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + "=" + value);
        }

        //lambda表达式
        System.out.println("-----------lambda表达式遍历--------");
        set.forEach(entry -> {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        });

        //迭代器
        System.out.println("--------迭代器遍历-------");
        Iterator<Map.Entry<String, String>> it = set.iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> entry = it.next();
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
    }
}
