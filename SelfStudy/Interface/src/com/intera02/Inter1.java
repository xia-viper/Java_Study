package com.intera02;

public interface Inter1 {
    public default void start(){
        System.out.println("start方法执行");
//        System.out.println("记录");
        log();
    }
    public default void stop(){
        System.out.println("stop方法执行");
//        System.out.println("记录");
        log();
    }
    // 私有方法,给默认方法服务
    private void log(){
        System.out.println("记录");
    }
    // 私有静态方法,给静态方法服务
    private static void log2(){
        System.out.println("log2方法执行");
    }
}
