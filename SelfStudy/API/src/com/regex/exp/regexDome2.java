package com.regex.exp;

public class regexDome2 {
    public static void main(String[] args) {
        String str = "19856133324";
        //分成三部分
        //第一部分：1 只能以1开头
        //第二部分：第二位是3-9之间的数字
        //第三部分：后面是9位是数字
        System.out.println("手机号的正则表达式");
        System.out.println(str.matches("1[3-9]\\d{9}"));
        System.out.println("13122542896".matches("1[3-9]\\d{9}"));
        System.out.println("13122542896".matches("1[3-9]\\d{9}"));
        System.out.println("13122542896".matches("1[3-9]\\d{9}"));

        //座机号码
        //第一部分：区号0\\d{2,3
        //第二部分：- 或者没有-  -?
        //第三部分：号码长度是5-10位,不能以0开头
        String str2 = "020-2324242";
        String regex = "0\\d{2,3}-?[1-9]\\d{4,9}";
        System.out.println("座机号码的正则表达式");
        System.out.println(str2.matches(regex));
        System.out.println("020-2324242".matches(regex));
        System.out.println("0347096927".matches(regex));
        System.out.println("0202324242".matches(regex));

        //邮箱号码
        //34025664@qq.com   zhangsan@itcast.cnn  dilay1234@163.com  dlei0999@ci.com.cn
        //第一部分：@的左边  \\w+  任意的字符数字下划线，至少出现一次
        //第二部分 @
        //第三部分 @的在右边  3.1 .的左边 [\\w&&^_]{2,}  任意字母加数字，不出现下划线，
        //3.2 .  \\.
        //3.3 大写字母和小写字母都可以，只能出现2-3次   [a-zA-Z]{2,3}
        //把3.2和3.3看成一个整体，出现1次或2次
        System.out.println("邮箱号码的正则表达式");
        String regex2 = "\\w+@[\\w&&[^_]]{2,}(\\.[a-zA-Z]{2,3}){1,2}";
        System.out.println("34025664@qq.com".matches(regex2));
        System.out.println("zha—_gsan@itcast.cnn".matches(regex2));//false
        System.out.println("zhangsan@itcast.cn".matches(regex2));
        System.out.println("dilay1234@163.com".matches(regex2));
        System.out.println("dlei0999@ci.com.cn".matches(regex2));

        //24小时制的正则表达式
        System.out.println("24小时制的正则表达式");
        String regex3 = "([01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d";
        System.out.println("12:34:56".matches(regex3));
        System.out.println("23:45:56".matches(regex3));
        System.out.println("01:23:45".matches(regex3));
        System.out.println("09:08:67".matches(regex3));

        System.out.println("24小时制的正则表达式优化方案");
        String regex4 = "([01]\\d|2[0-3]):([0-5]\\d){2}";
        System.out.println("12:34:56".matches(regex4));
    }
}
