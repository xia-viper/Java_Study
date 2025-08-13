package com.BigInterger.exp;

import java.math.BigInteger;

public class BintDome2 {
    public static void main(String[] args) {
        BigInteger bi1 = BigInteger.valueOf(10);
        BigInteger bi2 = BigInteger.valueOf(5);

        //加法
        BigInteger bi3 = bi1.add(bi2);
        System.out.println(bi3);
        System.out.println("-----------------");
        //减法
        BigInteger bi4 = bi1.subtract(bi2);
        System.out.println(bi4);
        System.out.println("-----------------");
        //乘法
        BigInteger bi5 = bi1.multiply(bi2);
        System.out.println(bi5);
        System.out.println("-----------------");
        //除法
        BigInteger bi6 = bi1.divide(bi2);
        System.out.println(bi6);
        System.out.println("-----------------");
        //取余
        BigInteger bi7 = bi1.remainder(bi2);
        System.out.println(bi7);
        System.out.println("-----------------");
        //除法：取余和商
        BigInteger[] bi8 = bi1.divideAndRemainder(bi2);
        System.out.println(bi8[0]);//商
        System.out.println(bi8[1]);//取余
        System.out.println("--------------------");

        //比较是否相同
        boolean result = bi1.equals(bi2);
        System.out.println(result);
        System.out.println("-----------------");

        //次幂
        BigInteger bi9 = bi1.pow(2);
        System.out.println(bi9);
        System.out.println("-----------------");

        //max
        BigInteger bi10 = bi1.max(bi2);
        System.out.println(bi10);
        System.out.println("-----------------");

        //min
        BigInteger bi11 = bi1.min(bi2);
        System.out.println(bi11);
        System.out.println("-----------------");

        //转为int类型整数，超出范围数据有误
        BigInteger bi12 = BigInteger.valueOf(2157483647L);
        int i = bi12.intValue();
        System.out.println(i);
        System.out.println("-----------------");

        //转为long类型整数，超出范围数据有误
        BigInteger bi13 = BigInteger.valueOf(2157483647L);
        long i2 = bi13.longValue();
        System.out.println(i2);
        System.out.println("-----------------");

        //转为double类型整数，超出范围数据有误
        double d = bi13.doubleValue();
        System.out.println(d);
        System.out.println("-----------------");

    }
}
