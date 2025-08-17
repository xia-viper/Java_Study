package com.lambda;

import java.util.Arrays;
import java.util.Comparator;

public class lmdDome2 {
    public static void main(String[] args) {
        Integer[] arr = {2, 3, 4, 5, 6, 7, 8, 9, 10};

//        Arrays.sort(arr, new Comparator<Integer>() {
//            @Override
//            public int compare(Integer o1, Integer o2) {
//                return o2 - o1;
//            }
//        });
//
//        //lamdba完整格式
//        Arrays.sort(arr, (Integer o1, Integer o2) -> {
//            return o2 - o1;
//        });

        //lambda省略格式
        //省略核心：可推到，可省略
        //1.参数类型可以省略
        System.out.println(Arrays.toString(arr));
    }
}