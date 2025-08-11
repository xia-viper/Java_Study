package com.animal.extend;

public class Test {
    //继承只能单继承，不能多继承，但可以多层继承
    //java中所有的类都直接或者间接继承Object类
    public static void main(String[] args) {
        //创建一个布偶猫的对象
        Ragdoll rg = new Ragdoll();
        rg.Eat();
        rg.CatchMouse();
        rg.Drink();
        System.out.println("---------------------");
        //创建一个哈士奇的对象
        Husky hy = new Husky();
        hy.BreakHome();
        hy.lookHome();
        hy.Eat();
        hy.Drink();

    }
}
