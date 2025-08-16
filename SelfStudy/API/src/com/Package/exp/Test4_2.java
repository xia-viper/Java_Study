package com.Package.exp;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Test4_2 {
    public static void main(String[] args) {
        //计算活了多少天
        LocalDate Id1 = LocalDate.of(1940,9,7);
        LocalDate Id2 = LocalDate.now();

        long days = ChronoUnit.DAYS.between(Id1,Id2);
        System.out.println(days);
    }
}
