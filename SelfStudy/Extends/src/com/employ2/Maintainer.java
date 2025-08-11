package com.employ2;

public class Maintainer extends AdminStaff{
    private String workcontent = "维护程序";
    public Maintainer(){
        super();
    }
    public Maintainer(String name, String id,  String workcontent){
        super(name,id,workcontent);
    }
    @Override
    public void work(){
        super.work();
        System.out.println("我是管理员"+ getName() + "，负责" + getWorkcontent());
    }
}
