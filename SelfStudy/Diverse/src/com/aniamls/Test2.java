package com.aniamls;

public class Test2 {
    public static void main(String[] args) {
        //用多态方式创建对象
        Animal2 a = new Dog2();
        a.eat();

        //多态的弊端：不能调用子类特有的方法
//        a.lookHome();
        //解决办法：向下转型
        //小细节：不能转换成其他类型的类
        //编译时不会报错，运行时会报错
        //解决办法：先判断一下，再向下转型
        if(a instanceof Dog2){  //判断a是否是Dog2类型的对象
            Dog2 d = (Dog2)a;
            d.lookHome();
        }
        if(a instanceof Cat2){
            Cat2 c = (Cat2)a;
            c.catchMouse();
        }
    }
}

class Animal2{
    public void eat(){
        System.out.println("动物吃东西");
    }
}

class Dog2 extends Animal2{
    @Override
    public void eat(){
        System.out.println("狗吃骨头");
    }
    public void lookHome(){
        System.out.println("狗看家");
    }
}

class Cat2 extends Animal2{
    @Override
    public void eat(){
        System.out.println("猫吃鱼");
    }
    public void catchMouse(){
        System.out.println("猫抓老鼠");
    }
}

