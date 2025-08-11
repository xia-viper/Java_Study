package com.inter.player;

public class BasketballCoach extends Coach {
    public BasketballCoach(){
        super();
    }
    public BasketballCoach(String name, int age){
        super(name,age);
    }

    @Override
    public void teach(){
        System.out.println("我是篮球教练，在教篮球");
    }
}
