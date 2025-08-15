package com.pachong.exp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PcDome2 {
    public static void main(String[] args) {
        String str = "Java自95问世以来，经历了很多版本，目前企业最多使用的Java8和Java11," + "" +
                "因为这两个版本是长期支持版本，下一个长期支持版本是Java17，相信在不久的将来Java17会登上历史舞台";

        // ?理解为前面的数据java
        //= 表示在java后面要跟随的数据，但在获取的时候，只获取前半部分
        String regex = "Java(?=8|11|17)";
        Pattern p  = Pattern.compile(regex);
        Matcher m = p.matcher(str);
        while (m.find()) {
            String s = m.group();
            System.out.println(s);
        }
        }
    }

