package com.lambda;

//lambda表达式注意点
//1.lambdaa表达式可以用来简化匿名内部类的书写
//2.lambda表达式只能简化函数式接口的匿名内部类的书写
//3.函数式接口：接口中只有一个抽象方法的接口
public class lmdDome1 {
    public static void main(String[] args) {
        //lambda表达式
//        method1(new Swim(){
//            @Override
//            public void swimming() {
//                System.out.println("我会游泳");
//            }
//        });

        //lambda改写
        method1(() -> {
            System.out.println("我会游泳");
        });
    }

    public static void method1(Swim s){
        s.swimming();
    }
}
//函数式接口
@FunctionalInterface
interface Swim{
    void swimming();
}
