package com.exp;

import org.w3c.dom.ls.LSOutput;

public class Car {
    String carName;
    String carColor;
    int carAge;

   public void show(){
       System.out.println(carName);
       System.out.println(carAge);
//       System.out.println(engineAge);  外部类无法直接访问内部类对象
       //必须创建对象进行方法的调用
       Engine e = new Engine();
       e.engineName = "引擎";
       System.out.println(e.engineName);
   }

    //内部类：内部类表示的事物是外部类的一部分，内部类单独表现没有任何意义
    class Engine{
        String engineName;
        String engineAge;

        public void show(){
            System.out.println(engineName);
            System.out.println(carName); //内部类可以直接访问外部类的元素
        }
    }
}
