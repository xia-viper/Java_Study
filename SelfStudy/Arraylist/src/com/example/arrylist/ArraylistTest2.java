package com.example.arrylist;

import java.util.ArrayList;

//ArrayList集合对整数的遍历
//ArrayList的泛型类型：Integer,String,Boolean,Long,Character,Byte,Float,Double
public class ArraylistTest2 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(100);
        list.add(99);
        list.add(98);
        list.add(97);
        list.add(96);
        System.out.print("(");
        for (int i = 0; i < list.size(); i++) {
            if(i == list.size() - 1){
                System.out.print(list.get(i));
            }else{
                System.out.print(list.get(i) + ", ");
            }
        }
        System.out.println(")");
    }
}
