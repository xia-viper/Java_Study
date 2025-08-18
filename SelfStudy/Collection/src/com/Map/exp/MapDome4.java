package com.Map.exp;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class MapDome4 {
    public static void main(String[] args) {
        Map<String,String> m = new HashMap<>();

        m.put("GG-bond","菲菲");
        m.put("郭靖","黄蓉");
        m.put("杨过","小龙女");

        //利用lambda表达式遍历
        m.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String key, String value) {
                System.out.println(key + "=" + value);
            }
        });
        System.out.println("----------------");

        m.forEach((key,value)->{
            System.out.println(key + "=" + value);
        });

    }
}
