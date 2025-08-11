package com.example.abs;

public abstract class Teacher extends Person{
    public Teacher() {
    }
    public Teacher(String name, int age) {
        super(name, age);
    }
    @Override
    public void work() {
        System.out.println("work");
    }
    public void teach(){
        System.out.println("teach");
    }
}
