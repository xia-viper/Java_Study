package com.example.a02;

public class Test {
    public static void main(String[] args) {
        Zi z1 = new Zi();
        //Zi z2 = new Zi("占山",23); 代码报错，因为子类无法继承父类的构造方法
    }
}

class Fu{
    String name;
    int age;
    public Fu(){

    }
    public Fu(String name,int age){
        this.name=name;
        this.age=age;
    }
}

class Zi extends Fu{
    //如果一个类中没有构造方法，虚拟机会自动分配一个空参构造
}
