package com.dogs.a03;

public class DogTest {
    public static void main(String[] args) {
        Huskey huskey = new Huskey();
        huskey.eat();
        huskey.drink();
        huskey.looHome();
        huskey.breakHome();
        System.out.println("----------------");

        ChineseDog chineseDog = new ChineseDog();
        chineseDog.eat();
        chineseDog.drink();
        chineseDog.looHome();
        System.out.println("----------------");

        SharPei sharPei = new SharPei();
        sharPei.eat();
        sharPei.drink();
        sharPei.looHome();
    }
}
