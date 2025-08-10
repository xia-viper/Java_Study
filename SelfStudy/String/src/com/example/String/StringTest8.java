package com.example.String;

public class StringTest8 {
    public static void main(String[] args) {
        String id = "32128120250808445X";
        //获取出生年月
        String birthyear = id.substring(6,10);
        String birthmonth = id.substring(10,12);
        String birthday = id.substring(12,14);
        System.out.println("出生年月为：" + birthyear + "年" + birthmonth + "月" + birthday + "日");
        //获取性别
        char gender = id.charAt(16);
        int num = gender - 48;
        if(num % 2 == 0){
            System.out.println("性别为：女");
        }else{
            System.out.println("性别为：男");
        }
    }
}
