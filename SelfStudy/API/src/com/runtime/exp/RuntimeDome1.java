package com.runtime.exp;

import java.io.IOException;

public class RuntimeDome1 {
    public static void main(String[] args) throws IOException {
        //1获取Runtime对象
        Runtime r1 = Runtime.getRuntime();
        Runtime r2 = Runtime.getRuntime();
        System.out.println(r1 == r2);

//        Runtime.getRuntime().exit(0); 退出虚拟机

        //2获取CPU的线程数
        System.out.println(Runtime.getRuntime().availableProcessors()); //16

        //3已经获取的内存大小
        System.out.println(Runtime.getRuntime().totalMemory() / 1024 / 1024); //1073741824

        //4获取总内存大小，单位byte字节
        System.out.println(Runtime.getRuntime().maxMemory() / 1024 / 1024); //3904

        //5剩余空间大小
        System.out.println(Runtime.getRuntime().freeMemory() / 1024 / 1024); //240

        //6运行cmd命令
//        Runtime.getRuntime().exec("notepad");
//        //运行cmd命令，打开计算器
//        Runtime.getRuntime().exec("calc");
//        //运行cmd命令，打开浏览器
//        Runtime.getRuntime().exec("chrome");
        //-s :默认1分钟后关机
        //-a :取消关机
        //-s -t指定时间关机
        //-r :重启
        Runtime.getRuntime().exec("shutdown -a");
    }
}
