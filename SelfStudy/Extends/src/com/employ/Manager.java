package com.employ;

public class Manager extends Employee{
    private double bonus;

    public Manager(){
        super();
    }
    //带全部参数的构造：父类+子类
    public Manager(String name, String id, int salary,double bonus ){
        super(name,id,salary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }
    public void setBonus(double bonus){
        this.bonus = bonus;
    }

    @Override
    public void work(){
        System.out.println("经理" + getName() + "在管理其他人");
    }
}

