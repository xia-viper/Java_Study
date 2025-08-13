package com.math.exp;

public class MathDome1 {
    public static void main(String[] args) {
        //abs(),绝对值
        System.out.println(Math.abs(-88));
        System.out.println(Math.abs(88));
        System.out.println(Math.absExact(-1111111111));
        System.out.println("--------------");
        //向上/下取整
        System.out.println(Math.ceil(12.34));//13
        System.out.println(Math.floor(12.54));//12
        System.out.println(Math.ceil(-12.34)); //向原点进位
        System.out.println(Math.floor(-12.54));//向远离原点方向进位
        System.out.println("-------------------");
        //四舍五入
        System.out.println(Math.round(12.34));
        System.out.println(Math.round(-12.54));
        System.out.println(Math.round(-12.34));
        System.out.println(Math.round(-12.54));
        System.out.println("--------------------");
        //获取两个数最大值
        System.out.println(Math.max(30,65));
        //获取最小值
        System.out.println(Math.min(30,65));
        //获取a的b次幂
        System.out.println("---------------------");
        System.out.println(Math.pow(8,2));
        System.out.println(Math.pow(2,-2)); //第二个参数尽量使用大于等于1的参数
        System.out.println("-----------------");
        //立方根，平凡根
        System.out.println(Math.sqrt(4)); //返回a的平凡根
        System.out.println(Math.cbrt(8)); //返回a的立方根
        System.out.println("---------------");
        for (int i = 0; i < 10; i++) {
            System.out.print(Math.floor(Math.random() * 100 ) + 1 + " ");
            //Math.random()   范围：[0.0,1.0）
            //*100        [0,100)
            //floor    去掉后面的小数
            //+1         【1，100.0】
        }
    }
}
