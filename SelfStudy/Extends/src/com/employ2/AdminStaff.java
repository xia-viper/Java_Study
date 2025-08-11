package com.employ2;

public class AdminStaff extends Employee{
    public AdminStaff(){
        super();
    }
    public AdminStaff(String name, String id,  String workcontent){
        super(name,id,workcontent);
    }
    @Override
    public void work(){
        System.out.println("我是行政部人员，负责行政");
    }
}
