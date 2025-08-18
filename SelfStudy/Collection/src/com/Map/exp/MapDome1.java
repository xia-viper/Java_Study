package com.Map.exp;

import java.util.HashMap;
import java.util.Map;

public class MapDome1 {
    public static void main(String[] args) {
        //创建Map集合
        Map<String,String> m = new HashMap<>();

        //添加元素
        //put方法细节：再添加数据的时候，如果键不存在，就直接添加，返回null
        //如果键存在，就会用新值替换旧值，并且返回旧值
        m.put("GG-bond","菲菲");
        m.put("郭靖","黄蓉");
        m.put("杨过","小龙女");
        m.put("尹志平","小龙女");


//        String value = m.put("杨过","lili");
//        System.out.println(value);
        System.out.println(m);

        //remove(Key) 根据键删除值
        String result = m.remove("杨过");
        System.out.println(result);

        //clear（） 清空集合
//        m.clear();
//        System.out.println(m);
        //containsKey(Key) 判断是否包含键
        boolean b = m.containsKey("郭靖");
        System.out.println(b);

        //containsValue(Value) 判断是否包含值
        boolean b1 = m.containsValue("黄蓉");
        System.out.println(b1);

        //isEmpty() 判断是否为空
        boolean b2 = m.isEmpty();
        System.out.println(b2);

        //size() 集合的长度
        int size = m.size();
        System.out.println(size);

        System.out.println(m);
    }
}
