package com.regex.exp;

public class regexDome3 {
    public static void main(String[] args) {
        //用户名要去：只能是字母、数字、下划线，长度在4-16之间
        String regex1 = "[a-zA-Z0-9_]{4,16}";
        System.out.println("zhangsan".matches(regex1));
        System.out.println("123456_".matches(regex1));
        System.out.println("$12345ZX".matches(regex1));
        System.out.println("--------------------------");

        //身份证号码简单匹配
        String regex2 = "[1-9]\\d{16}[\\d(?i)x]";
        System.out.println("44030519850601001X".matches(regex2));
        System.out.println("44030519850601001x".matches(regex2));
        System.out.println("--------------------------");
        //忽略大小写的书写方式
        String regex3 = "(?i)abc";
        System.out.println("ABc".matches(regex3));
        String regex4 = "a(?i)bc";  //a后面的元素不区分大小写
        System.out.println("Abc".matches(regex4));
        System.out.println("aBC".matches(regex4));

        //身份证的严格判断
        //地区  6位数字，不能以0开头
        //年份  18|19|20 加两个任意数字
        //月份  0开头 0-9  1开头 0-2
        //日期  0，1，2开头，0-9  9开头 0，1，2
        //校验码  四位数字，前三位是任意数字，最后一位可以是数字，也可以是X，x
        System.out.println("-----------------------------");
        String regex5 = "[1-9]\\d{5}(18|19|20)\\d{2}(0[1-9]|1[0-2])(0[0-9]|[12]\\d|[3][01])\\d{3}[\\dXx]";
        System.out.println("34252020251124442X".matches(regex5));
    }
}
