package com.regex.exp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class regexDome4 {
    public static void main(String[] args) {
        //贪婪爬取：尽可能多的去爬取  java中的默认爬取方式
        //非贪婪爬取：尽可能少的去爬取
        String str = "abbbbbbbbbbbbbbbbbbbbbbbbaaaaaaaaaaa";
        String regex = "ab+";
        String regex2 = "ab+?";
        Pattern p  = Pattern.compile(regex);
        Matcher m = p.matcher(str);
        while (m.find()) {
            String s = m.group();
            System.out.println(s);  //abbbbbbbbbbbbbbbbbbbbbbbbaaaaaaaaaaa
        }
        p = Pattern.compile(regex2);
        m = p.matcher(str);
        while (m.find()) {
            String s = m.group();
            System.out.println(s);  //ab
        }

    }
}
