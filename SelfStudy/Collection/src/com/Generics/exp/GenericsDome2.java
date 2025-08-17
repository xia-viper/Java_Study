package com.Generics.exp;

import java.util.Arrays;

//泛型类  如果不确定类型，就用E表示
public class GenericsDome2 <E>{
    Object[] obj = new Object[10];
    int size;


    //E:表示不确定的类型
    public boolean add(E  e){
        obj[size] = e;
        size++;
        return true;
    }

    public E get(int index){
        return (E)obj[index];
    }

    @Override
    public String toString() {
        return Arrays.toString(obj);
    }
}
