package com.BigDecima.exp;

import java.math.BigDecimal;

//DigDecimal可以解决小数运算的失真
public class BDenimaDome1 {
    public static void main(String[] args) {
        //1.通过传递double的小数bug
        //这种方法可能是不精确的，不建议使用
        BigDecimal bd1 = new BigDecimal(0.01);
        BigDecimal bd2 = new BigDecimal(0.09);
        System.out.println(bd1);//0.01000000000000000020816681711721685132943093776702880859375
        System.out.println(bd2);//0.0900000000000000020816681711721685132943093776702880859375

        //2.通过传递字符串的方式
        //这种方法是精确的，建议使用
        BigDecimal bd3 = new BigDecimal("0.01");
        BigDecimal bd4 = new BigDecimal("0.09");
        BigDecimal bd5 = bd3.add(bd4);
        System.out.println(bd3);//0.01
        System.out.println(bd4);//0.09
        System.out.println(bd5);//0.10

        //3.通过静态方法获取对象
        BigDecimal bd6 = BigDecimal.valueOf(10);
        System.out.println(bd6);

        //如果表示的数字不大，可以使用静态方法创建对象
        //如果表示的数字很大，建议使用构造方法创建对象

        BigDecimal bd7 = BigDecimal.valueOf(1000000000000000000L);
        System.out.println(bd7);

        //如果我们 传递的是0~10之间的整数，包含0，包含10，那么方法会返回已经创建好的对象，不会new
        BigDecimal bd8 = BigDecimal.valueOf(10);
        BigDecimal bd9 = BigDecimal.valueOf(10.0);
        BigDecimal bd10 = BigDecimal.valueOf(10);
        System.out.println(bd8 == bd9); //false
        System.out.println(bd8 == bd10);//true
    }
}
