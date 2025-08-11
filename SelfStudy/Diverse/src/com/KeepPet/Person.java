package com.KeepPet;

public class Person {
    private String name;
    private int age;

    public Person(){

    }
    public Person(String name,int age){
        this.name=name;
        this.age=age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

//    public void KeepPet(Dog dog,String something){
//        System.out.println("年龄为"+age+"岁的"+name+"养了一只"
//                +dog.getColor() +"的" + dog.getAge() + "岁的狗");
//        dog.eat(something);
//    }
//    public void KeepPet(Cat cat,String something){
//        System.out.println("年龄为"+age+"岁的"+name+"养了一只"
//                +cat.getColor() +"的" + cat.getAge() + "岁的猫");
//        cat.eat(something);
//    }

    public void KeepPet(Animal a,String something){
        System.out.println("年龄为"+age+"岁的"+name+"养了一只"
                +a.getColor() +"的" + a.getAge() + "岁的"+a.getClass().getSimpleName());
        a.eat(something);
    }
}
