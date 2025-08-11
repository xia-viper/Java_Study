package com.employ2;

public class Buyer extends AdminStaff{
    private String workcontent = "购买商品";
    public Buyer(){
        super();
    }
    public Buyer(String name, String id,  String workcontent){
        super(name,id,workcontent);
    }
    @Override
    public void work(){
        super.work();
        System.out.println("我是采买专员"+ getName() + "，负责" + getWorkcontent());
    }
}
