package com.intera03;

public class InterImp extends InterAdapter{

    //接口适配器结构：定义一个适配器类实现接口，对接口中的方法进行空实现
    //具体的实现类继承适配器类，根据需要重写方法，避免在实现指定接口功能的时候重写指定接口的所有方法
    @Override
    public void method5(){
        System.out.println("只调用method5方法");
    }
}
