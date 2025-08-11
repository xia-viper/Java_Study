package com.employ2;

public class Test {
    public static void main(String[] args) {
        Lecturer le = new Lecturer("张三","1001","讲课教学");
        le.work();
        System.out.println("------------------");
        Tutor tu = new Tutor("李四","1002","辅导教学");
        tu.work();
        System.out.println("------------------");
        Maintainer ma = new Maintainer("王五","1003","维护程序");
        ma.work();
        System.out.println("------------------");
        Buyer bu = new Buyer("赵六","1004","购买商品");
        bu.work();
    }
}
