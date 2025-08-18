package com.tree.exp;

import java.util.TreeSet;

public class TreeSetTest {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan",23,90,99,62);
        Student s2 = new Student("lisi",24,90,98,50);
        Student s3 = new Student("wangwu",25,80,70,62);
        Student s4 = new Student("zhaoliu",26,70,99,82);
        Student s5 = new Student("sunqi",27,90,99,88);

        TreeSet<Student> ts = new TreeSet<Student>();
        ts.add(s1);
        ts.add(s2);
        ts.add(s3);
        ts.add(s4);
        ts.add(s5);

        System.out.println(ts);

        for (Student t : ts) {
            int sum = t.getChinese() + t.getMath() + t.getEnglish();
            System.out.println("姓名:" + t.getName() + " 总成绩:" + sum);
            System.out.println(t);
        }
    }

}
