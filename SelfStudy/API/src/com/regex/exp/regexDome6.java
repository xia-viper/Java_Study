package com.regex.exp;

public class regexDome6 {
    public static void main(String[] args) {
        //捕获分组练习
        //1.判断一个字符串的首字母和末尾字符是否一致
        // \\组号 把X组的内容再拿出来
        String regex1 = "(.).+\\1";
        System.out.println("a123a".matches(regex1));
        System.out.println("1231".matches(regex1));
        System.out.println("a123".matches(regex1));
        System.out.println("----------------");
        //2.判断一个字符串的首字母和末尾字符是否一致?可以有多个字符
        String regex2 = "(.)+.+\\1";
        System.out.println("abc123abc".matches(regex2));
        System.out.println("123abc123".matches(regex2));
        System.out.println("12a45612a".matches(regex2));
        System.out.println("123456".matches(regex2));
        System.out.println(("-------------------------"));
        //3.判断一个字符串的首字母和末尾字符是否一致?可以有多个字符,开始部分的美俄个字符需要一致
        // （.）把首字母看成一组
        //  \\1:把首字母拿出来使用
        String regex3 = "((.)\\2*).+\\1";
        System.out.println("aaa123aaa".matches(regex3));
        System.out.println("a123a".matches(regex3));
        System.out.println("abc123abc".matches(regex3));
    }
}
