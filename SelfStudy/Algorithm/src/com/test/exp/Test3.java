package com.test.exp;

//猴子吃桃，递归问题
public class Test3 {
    public static void main(String[] args) {
        System.out.println(getPeach(1));//第1天有多少个桃子
    }

    public static int getPeach(int day){
        if(day <= 0 || day > 10){
            System.out.println("输入的天数有误");
            return -1;
        }else if(day == 10){
            return 1;
        }else{
            return (getPeach(day + 1) + 1) * 2 ;
        }
    }
}
