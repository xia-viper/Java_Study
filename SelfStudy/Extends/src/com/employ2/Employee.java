package com.employ2;

public class Employee {
    private String name;
    private String id;
    private String workcontent;

    public Employee(){

    }
    public Employee(String name, String id,  String workcontent){
        this.name = name;
        this.id = id;
        this.workcontent = workcontent;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }
    public void setSorkcontent(String workcontent){
        this.workcontent = workcontent;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }
    public String  getWorkcontent() {
        return workcontent;
    }

    public void work(){
        System.out.println("员工" + getName()+"在"+ getWorkcontent() );
    }
}
