package com.example.a02;

public class Test2 {
    public static void main(String[] args) {
        Zi2 z2 = new Zi2();
        z2.ziShow();
    }
}

class Fu2{
    String name = "fu";
}

class Zi2 extends Fu2{
    String name = "Zi";
    public void ziShow(){
        String name = "zishou";
        System.out.println(name);//就近原则：zishow
        System.out.println(this.name);//直接去本类位置找：Zi
        System.out.println(super.name); //Fu  调用父类的属性
    }
}
