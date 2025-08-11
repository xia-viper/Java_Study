package com.example.a02;

public class Test3 {
    public static void main(String[] args) {
        Student s = new Student();
        s.lunch();
        System.out.println("=====================");
        OverseasStudent os = new OverseasStudent();
        os.lunch();
    }
}

class Person{
    //父类的方法不能满足现在的需求，需要把此方法重写
    //子类重写父类的方法，需要和父类的方法名称、参数列表、返回值类型一致

    public void eat(){
        System.out.println("吃米饭，吃菜");
    }

    public void drink(){
        System.out.println("喝开水");
    }
}

class Student extends Person{
    public void lunch(){
        //先在本类查看eat和drink方法，如果没有，就会调用父类继承下来的eat和drink方法
        this.eat();
        this.drink();

        //直接使用父类的方法
        super.eat();
        super.drink();

    }
}

class OverseasStudent extends Person{
    public void lunch(){
        this.eat();
        this.drink();

        super.eat();
        super.drink();
    }
    //方法的重写
    @Override
    public void eat(){
        System.out.println("吃牛排,吃面包");
    }
    @Override
    public void drink(){
        System.out.println("喝凉水");
    }
}