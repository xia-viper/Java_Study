package com.employ2;

public class Lecturer extends Teacher{
    private String workcontent = "讲课教学";
    public Lecturer(){
        super();
    }
    public Lecturer(String name, String id, String workcontent){
        super(name,id,workcontent);
        this.workcontent = workcontent;
    }
    @Override
    public void work(){
        super.work();
        System.out.println("我是讲师"+ getName() + "，负责" + getWorkcontent());
    }
}
