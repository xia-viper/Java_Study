package com.BigInterger.exp;

import java.math.BigInteger;
import java.util.Random;

public class BintDome1 {
    public static void main(String[] args) {
        //BigInteger的三种创建方式
        //public DigInteger(int num,Random rnd)
        //public BigInteger(String val)
        //public BigInteger(String val, int radix)


        //1.获得一个随机大整数
        //字符串中必须是整数
        Random random = new Random();
//        for (int i = 0; i < 100; i++) {
//            BigInteger bi1 = new BigInteger(4,random);
//            System.out.println(bi1); //0~2的4次方 - 1
//        }

        //2.获取一个指定的大整数
        BigInteger bi2 = new BigInteger("1234567890");
        System.out.println(bi2);

        //3.获取指定进制的大整数
        BigInteger bi3 = new BigInteger("100",2);
        System.out.println(bi3);//4    (2进制的100) //2进制中只有0和1
        BigInteger bi4 = new BigInteger("100",10);
        System.out.println(bi4);//100  (10进制的100)

        //4.在静态方法获取BigInteger的对象，内部有优化
        //1表示范围比较小，在long取值范围之内，如果哦超出范围就不行了
        BigInteger bi5 = BigInteger.valueOf(100);
        System.out.println(bi5);

    }
}
