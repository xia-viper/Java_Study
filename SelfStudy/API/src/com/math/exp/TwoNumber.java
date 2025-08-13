package com.math.exp;

//个位的平方加十位的平方等于这个数
public class TwoNumber {
    public static void main(String[] args) {
        int count = 0;
        for(int i = 10; i < 100; i++){
            int ge = i % 10;
            int shi =i / 10 % 10;
            double sum = Math.pow(ge,2) + Math.pow(shi,2);
            if(sum == i){
                count++;
                System.out.println(i);
            }
        }
        System.out.println("一共有"+ count + "个平方数");
    }
}
