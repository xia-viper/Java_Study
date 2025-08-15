package com.pachong.exp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PcDome1 {
    public static void main(String[] args) {
        //Pattern:表示正则表达式
        //Matcher:表示匹配器
        String str = "Java自95问世以来，经历了很多版本，目前企业最多使用的Java8和Java11," + "" +
                "因为这两个版本是长期支持版本，下一个长期支持版本是Java17，相信在不久的将来Java17会登上历史舞台";

        //method(str);

        Pattern p = Pattern.compile("Java\\d{0,2}");
        Matcher m = p.matcher(str);
        //利用循环获取
        while(m.find()){        //查找大串中是否有符合规则的小串
            String s = m.group();
            System.out.println(s);
        }
    }
    private static void method(String str){
        Pattern p = Pattern.compile("Java\\d{0,2}");
        //获取文本匹配器的对象
        //str:大串
        //p:规则
        //m要在str中招符合p规则的小串
        Matcher m = p.matcher(str);

        //find():查找大串中是否有符合规则的小串
        //如果没有就返回false
        //如果有，就返回true，在底层记录下小串的开始索引和结束索引+1
        boolean b = m.find();

        //方法根据底层的find方法记录的索引进行字符串的截取
        //（0，4）但是不包括4索引
        //把截取的字串进行返回
        String s1 = m.group();
        System.out.println(s1);

        //第二次调用find方法，会继续读取后面的内容
        //读到第二个满足规则的小串，会记录下小串的索引
        b = m.find();
        String s2 = m.group();
        System.out.println(s2);
    }
}
