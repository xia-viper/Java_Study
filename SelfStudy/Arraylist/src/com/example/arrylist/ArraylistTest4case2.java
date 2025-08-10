package com.example.arrylist;

import java.util.ArrayList;

public class ArraylistTest4case2 {
    public static void main(String[] args) {
        ArrayList<User> list = new ArrayList<>();
        User u1 = new User("heima001","张三","123456");
        User u2 = new User("heima002","李四","123912");
        User u3 = new User("heima003","王五","123qwer");
        list.add(u1);
        list.add(u2);
        list.add(u3);

       int index = getIndex(list,"heima001");
        System.out.println(index);
    }

    //需求：判断集合中是否存在指定的i
    //如果存在，返回该元素的索引
    //如果不存在，返回-1
    public static int getIndex(ArrayList<User> list, String id){
        for (int i = 0; i < list.size(); i++) {
            User u = list.get(i);
            String userId = u.getId();
            if(userId.equals(id)){
                return i;
            }
        }
        return -1;
    }
}
