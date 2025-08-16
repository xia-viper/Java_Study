package com.zhengze;

import java.time.Instant;

public class ZoneidDome2 {
    public static void main(String[] args) {
        //获得当前地区的Instant
        Instant instant = Instant.now();
        System.out.println(instant);

        //根据（秒/毫秒/纳秒）获得Instant
        Instant instant1 = Instant.ofEpochSecond(0L);
        System.out.println(instant1);
        Instant instant2 = Instant.ofEpochSecond(1L, 1000000000L);//1秒后
        System.out.println(instant2);
    }
}
