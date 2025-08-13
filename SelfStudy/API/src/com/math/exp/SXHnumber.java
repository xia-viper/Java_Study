package com.math.exp;

//水仙花数
//水仙花数是指一个三位数，其各位数字的立方和等于该数本身
public class SXHnumber {
    public static void main(String[] args) {
        int count = 0;
        for(int i =100; i<=999; i++){
            int ge = i % 10;
            int shi = i / 10 % 10;
            int bai = i / 100 % 10;
            double sum = Math.pow(ge,3) + Math.pow(shi,3) + Math.pow(bai,3);
            if(sum == i){
                count++;
                System.out.println(i);
            }
        }
        System.out.println("一共有"+ count + "个水仙花数");
    }
}
