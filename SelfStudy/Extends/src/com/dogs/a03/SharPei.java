package com.dogs.a03;

public class SharPei extends Dog{
    @Override
    public void eat(){
        super.eat(); //在父类的基础上，添加额外的属性
        System.out.println("啃骨头");
    }
}
