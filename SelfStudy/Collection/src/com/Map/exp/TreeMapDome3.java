package com.Map.exp;

import java.util.StringJoiner;
import java.util.TreeMap;

//需求：统计字符串中每个字符出现的次数,并对结果进行排序
public class TreeMapDome3 {
    public static void main(String[] args) {
        TreeMap<Character,Integer> tm = new TreeMap<>();

        String s = "aababcabcdabcde";

        for (int i = 0; i < s.length(); i++) {
            //获取字符
            char c = s.charAt(i);
            //判断是否包含该字符
            //如果包含,当前字符又出现了一次,则将该字符的次数+1
            //如果不包含,当前字符第一次出现,则将该字符添加到集合中,次数为1
            if(tm.containsKey(c)){
                //获取该字符的次数
                //先把已经存在的次数拿出来
                int count = tm.get(c);
                //次数+1
                count++;
                //将次数添加到集合中
                tm.put(c,count);
            }else{
                //如果不包含,当前字符第一次出现,则将该字符添加到集合中,次数为1
                tm.put(c,1);
            }
        }
//        System.out.println(tm);
        //遍历集合，按照指定格式输出
        //StringBuilder
        StringBuilder sb = new StringBuilder();
        tm.forEach((key,value)->{
            sb.append(key).append("(").append(value).append(")");
        });
        System.out.println(sb);


        //StringJoiner
        StringJoiner sj = new StringJoiner("","","");
        tm.forEach((key,value)->{
            sj.add(key+"("+value+")");
        });
        System.out.println(sj);
    }
}
