package com.employ2;

public class Tutor extends Teacher{
    private String workcontent = "辅导教学";
    public Tutor(){
        super();
    }
    public Tutor(String name, String id,  String workcontent){
        super(name,id,workcontent);
    }
    @Override
    public void work(){
        super.work();
        System.out.println("我是助教"+ getName() + "，负责" + getWorkcontent());
    }
}
