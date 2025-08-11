package com.employ;

public class Employee {
    private String name;
    private String id;
    private int  salary;

    public Employee(){

    }
    public Employee(String name, String id, int salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public int getSalary() {
        return salary;
    }

    public void work(){
        System.out.println("员工" + getName() + "在工作");
    }
    public void eat(){
        System.out.println("员工" + getName() + "在吃米饭");
    }
}
