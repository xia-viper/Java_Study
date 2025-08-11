package com.employ;

public class Cook extends Employee{
    public Cook(){
        super();
    }
    public Cook(String name, String id, int salary){
        super(name,id,salary);
    }

    @Override
    public void work(){
        System.out.println("厨师" + getName() + "在炒菜");
    }
}
