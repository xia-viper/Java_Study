package com.Generics.exp;

import java.util.ArrayList;

public class ListUtil{
    private ListUtil(){

    }

    //泛型方法   <E>要在修饰符后添加
    public static <E> void addAll(ArrayList<E> list,E e1,E e2,E e3){
        list.add(e1);
        list.add(e2);
        list.add(e3);
    }
}
