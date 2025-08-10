package com.example.arrylist;

import java.util.ArrayList;

public class ArraylisTest5 {
    public static void main(String[] args) {
        ArrayList<Phone> list = new ArrayList<>();
        Phone p1 = new Phone("小米",1000);
        Phone p2 = new Phone("苹果",8000);
        Phone p3 = new Phone("锤子",2999);

        list.add(p1);
        list.add(p2);
        list.add(p3);
        //定义一个集合来接收价格低于3000的手机
        ArrayList<Phone> PhoneInfo = getPrice(list,3000);
        //遍历集合
        for (int i = 0; i < PhoneInfo.size(); i++) {
            Phone p = PhoneInfo.get(i);
            System.out.println(p.getBrand() + " " + p.getPrice());
        }
    }

    //返回一个对象
    public static ArrayList<Phone> getPrice(ArrayList<Phone> list, int price){
        //定义一个集合，用于存储价格低于3000的手机
        ArrayList<Phone> resultList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            Phone p = list.get(i);
            int pPrice = p.getPrice();
            if(pPrice < 3000){
                //如果价格低于3000，添加到结果集合中
                resultList.add(p);
            }
        }
        return resultList;
    }
}
