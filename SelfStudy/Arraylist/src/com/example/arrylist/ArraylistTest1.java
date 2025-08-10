package com.example.arrylist;

import java.util.ArrayList;

//ArrayList集合对字符串的遍历
public class ArraylistTest1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("点赞了吗");
        list.add("投币了吗");
        list.add("关注了吗");
        list.add("分享了吗");
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            if(i == list.size() - 1){
                System.out.print(list.get(i));
            }else{
                System.out.print(list.get(i) + ", ");
            }
        }
        System.out.println("]");
    }
}
