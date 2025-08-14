package com.BigDecima.exp;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BDecimalDome2 {
    public static void main(String[] args) {
        BigDecimal bd1 = BigDecimal.valueOf(10.0);
        BigDecimal bd2 = BigDecimal.valueOf(2.0);

        BigDecimal bd3 = bd1.add(bd2);
        System.out.println(bd3);//12.0

        BigDecimal bd4 = bd1.subtract(bd2);
        System.out.println(bd4);//8.0

        BigDecimal bd5 = bd1.multiply(bd2);
        System.out.println(bd5);//20.0

        BigDecimal bd6 = bd1.divide(bd2);
        System.out.println(bd6);//5

        //除法除不尽的情况下，需要指定保留几位小数，以及舍入模式
        BigDecimal bd7 = BigDecimal.valueOf(10.0);
        BigDecimal bd8 = BigDecimal.valueOf(3.0);
        BigDecimal bd9 = bd7.divide(bd8,3, RoundingMode.HALF_UP);//half_up四舍五入
        System.out.println(bd9);//3.333
        BigDecimal bd10 = bd7.divide(bd8,3, RoundingMode.FLOOR);//floor向下取整
        System.out.println(bd10);//3.333
    }
}
