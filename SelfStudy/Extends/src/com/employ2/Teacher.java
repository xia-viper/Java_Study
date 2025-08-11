package com.employ2;

public class Teacher extends Employee{
    public Teacher(){
        super();
    }
    public Teacher(String name, String id,  String workcontent){
        super(name,id,workcontent);
    }
    @Override
    public void work(){
        System.out.println("我是教研部人员，负责教学");
    }
}
