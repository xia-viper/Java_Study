package com.example.String;

//StringBuilder可以看作一个容器，创建之后内容可变：提高字符串的操作效率
public class StringBuilderDome1 {
    public static void main(String[] args) {
        //创建StringBuilder对象
        StringBuilder sb = new StringBuilder("toubi");
        //添加字符串，所有的基本数据类型都可以直接添加
        sb.append("abc");
        sb.append(123);
        sb.append(true);
        sb.append(2.3);
        System.out.println("添加元素后的结果为：" + sb);

        //反转
        sb.reverse();
        System.out.println("反转后的结果："+sb);

       //length的用法
        System.out.println("Builder对象长度为：" + sb.length());

        //把StringBUiler对象转为字符串
        String str = sb.toString();
        System.out.println("转为字符串的结果：" + str);

    }
}
