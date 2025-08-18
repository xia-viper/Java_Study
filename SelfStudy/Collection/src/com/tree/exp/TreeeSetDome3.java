package com.tree.exp;

import java.util.Comparator;
import java.util.TreeSet;

public class TreeeSetDome3 {
    public static void main(String[] args) {
        //比较器
        TreeSet<String> ts = new TreeSet<String>(new Comparator<String>(){
            @Override
            public int compare(String o1, String o2) {
                //按照字符串的长度排序
                int i = o1.length() - o2.length();
                //如果长度相等，再按照字符串的第一个字符的编码值排序
               i =  i == 0 ? o1.compareTo(o2) : i;
                return i;
            }
        });

        //改成lambda表达式
//        TreeSet<String> ts2 = new TreeSet<String>((o1, o2) -> {
//            int i = o1.length() - o2.length();
//            i = i == 0 ? o1.compareTo(o2) : i;
//            return i;
//        });

        ts.add("c");
        ts.add("ab");
        ts.add("df");
        ts.add("qwer");

        System.out.println(ts); //[ab, c, df, qwer]  默认排序规则：按照字符串的第一个字符的编码值排序
    }
}
