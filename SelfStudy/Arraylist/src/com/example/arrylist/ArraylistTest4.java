package com.example.arrylist;

import java.util.ArrayList;

//需求：判断集合中是否存在指定的id
public class ArraylistTest4 {
    public static void main(String[] args) {
        ArrayList<User> list = new ArrayList<>();
        User u1 = new User("heima001","张三","123456");
        User u2 = new User("heima002","李四","123912");
        User u3 = new User("heima003","王五","123qwer");
        list.add(u1);
        list.add(u2);
        list.add(u3);

        boolean flag = contains(list,"heima0010");
        System.out.println(flag);
    }

    public static boolean contains(ArrayList<User> list, String id){
        for (int i = 0; i < list.size(); i++) {
            User u = list.get(i);
            String uId = u.getId();
            if(uId.equals(id)){
                //如果集合中存在该id，返回true
                return true;
            }
        }
        //如果集合中不存在该id，返回false
        return false;
    }
}
