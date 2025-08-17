package com.test.exp;

//爬楼梯
//
public class Test4 {
    public static void main(String[] args) {
        System.out.println(getClimb(20));
    }
    public static int getClimb(int step){
        if(step <= 0){
            return 0;
        }else if(step ==1){
            return 1;
        }else if(step == 2){
            return 2;
        }else{
            return getClimb(step-1)+getClimb(step-2);
        }
    }
}
