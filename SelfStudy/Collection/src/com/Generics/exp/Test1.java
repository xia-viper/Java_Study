package com.Generics.exp;

import java.util.ArrayList;

public class Test1 {
    public static void main(String[] args) {

    }


    //定义一个方法：能养所有的猫，但不能养狗
    public static void keepPet1(ArrayList<? extends Cat> list){

    }

    //定义一个方法：能养所有的狗，但不能养猫
    public static void keepPet2(ArrayList<? extends Dog> list){

    }
    //定义一个方法：能养所有的动物
    public static void keepPet3(ArrayList<? extends Animal> list){
    }

}
