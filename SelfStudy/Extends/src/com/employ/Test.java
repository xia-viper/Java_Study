package com.employ;

public class Test {
    public static void main(String[] args) {
        Manager m = new Manager("李四","manager001",15000,2500.92);
        System.out.println("经理的姓名："+m.getName());
        System.out.println("经理的工号："+m.getId());
        System.out.println("经理的工资："+m.getSalary());
        System.out.println("经理的奖金："+m.getBonus());
        m.work();
        m.eat();
        System.out.println("------------------");
        Cook c = new Cook("张三","cook002",8000);
        System.out.println("厨师的姓名："+c.getName());
        System.out.println("厨师的工号："+c.getId());
        System.out.println("厨师的工资："+c.getSalary());
        c.work();
        c.eat();
    }
}
