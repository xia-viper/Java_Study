package com.object.exp;

public class objDOme4 {
    public static void main(String[] args) throws CloneNotSupportedException {
        //先创建一个对象
        int[] data = {1,2,3,4,5,6,7,8,9,10,11};
        User u1 = new User(1,"张三","123","D:\\java.heima\\self-study\\SelfStudy\\API\\src\\com\\object\\exp\\objDOme4.java",data);
        //克隆一个对象
        //方法会帮我们创建一个对象，并把源对象中的数据拷贝过去
        //1.重写Object的clone()方法
        //2.创建对象使用clone()就可以了


        //Object的克隆是浅克隆
        //浅克隆：克隆对象和源对象的引用类型数据指向的是同一个内存地址
        //深克隆：克隆对象和源对象的引用类型数据指向的是不同的内存地址
        int[] arr = u1.getData();
        arr[0] = 100;
        User u2 = (User) u1.clone();
        System.out.println(u1);
        System.out.println(u2);
    }
}
