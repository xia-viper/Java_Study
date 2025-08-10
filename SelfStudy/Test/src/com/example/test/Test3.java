package com.example.test;

import java.util.Random;

public class Test3 {
    public static void main(String[] args) {
        //定义大小写字母数组长度
        char[] chs = new char[52];
        for (int i = 0; i < chs.length; i++) {
            if(i <= 25){
                //添加小写字母
                chs[i] = (char)(97 + i);
            }else{
                //添加大写字母
                chs[i]  =(char)(65 + i - 26);
            }
        }
        String result = "";
        //创建随机数对象
      Random r =  new Random();
      int index = r.nextInt(chs.length);
      //遍历四次
        for (int i = 0; i < 4; i++) {
            index = r.nextInt(chs.length);
            //System.out.println(chs[index]);
            result += chs[index];
        }
        int number = r.nextInt(10);
        //生成最终结果
        result = result + number;
        System.out.println(result);
    }
}
