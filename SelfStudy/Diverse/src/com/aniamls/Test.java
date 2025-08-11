package com.aniamls;

public class Test {
    public static void main(String[] args) {
        //用多态方式创建对象
        Animal a = new Dogs();
        //调用成员的变量遵循规则：编译看左边，运行也看左边
        //编译看左边：javac编译代码的时候，会看左边的父类有没有这个变量，如果有，编译成功，没有，编译失败
        //运行也看左边：java代码运行的时候，实际获取的就是左边父类中成员变量的值
        System.out.println(a.name);  //动物

        //调用成员方法的时候遵循规则：编译看左边，运行看右边
        //编译看左边：javac编译代码的时候，会看左边的父类有没有这个方法，如果有，编译成功，没有，编译失败
        //运行看右边：java代码运行的时候，实际调用的就是右边子类中的方法
        a.show();
    }
}

class Animal{
    String name = "动物";

    public void show(){
        System.out.println("Animal-----show");
    }
}

class Dogs extends Animal{
    String name = "狗";
    @Override
    public void show(){
        System.out.println("Dogs-----show");
    }
}

class Cats extends Animal{
    String name = "猫";
    @Override
    public void show(){
        System.out.println("Cats-----show");
    }
}