package com.example.String;


import java.util.Scanner;

//金额转换
public class StringTest6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int money;
        while(true){
            System.out.println("请输入一个金额：");
            money = sc.nextInt();
            if(money >= 0 && money <=999999){
                break;
            }else{
                System.out.println("金额无效");
            }
        }
//        System.out.println(money);
        //定义一个字符串存放钱的大写
        String moneyStr = "";
        while(true){
            int ge = money % 10;
            String capitalNumber = getCapitalNumber(ge);
//            System.out.println(capitalNumber);
            //从左往右往里面存
            moneyStr =capitalNumber + moneyStr;
            money = money / 10;
            if(money == 0){
                break;
            }
        }

        //3.在前面补0
        int count = 7 - moneyStr.length();
        for (int i = 0; i < count; i++) {
            moneyStr = "零" + moneyStr;
        }
        System.out.println(moneyStr);

        //4.插入单位
        String[] arr = {"佰","拾","万","仟","佰","拾","元"};
        String result = "";
        for (int i = 0; i < moneyStr.length(); i++) {
            char c = moneyStr.charAt(i);
            //把大写数字和单位添加到result中
            result += c + arr[i];
        }
        System.out.println(result);
    }

    //定义一个方法把数字变成大写的中文
    public static String getCapitalNumber(int number){
        String[] arr = {"零","壹","贰","叁","肆","伍","陆","柒","捌","玖"};
        return arr[number];
    }
}
