package com.example.extend;

public class Test {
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
