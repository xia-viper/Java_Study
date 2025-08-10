package com.example.methods;

public class MethhodDome5 {
    public static int getPrimeter(int length, int width) {
        int perimeter = (length + width) * 2;
        return perimeter;
    }

    public static void main(String[] args) {
        int perimeter1 = getPrimeter(10, 20);
        int perimeter2 = getPrimeter(50, 30);
        if(perimeter1 == perimeter2){
            System.out.println("周长相等");
        }else if(perimeter1 > perimeter2){
            System.out.println("周长1大于周长2");
        }else{
            System.out.println("周长1小于周长2");
        }
    }
}
