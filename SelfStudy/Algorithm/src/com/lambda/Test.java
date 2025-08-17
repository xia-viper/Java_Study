package com.lambda;

import java.util.Arrays;
import java.util.Comparator;

public class Test {
    public static void main(String[] args) {
        String[] arr = {"abc","a","aaaaaaaa","abcd","helloworld"};
//        Arrays.sort(arr,new Comparator<String>() {
//            @Override
//            public int compare(String o1, String o2) {
//                return o1.length() - o2.length();
//            }
//        });
        //lambda
        //2.参数类型可以省略
        Arrays.sort(arr,(o1,o2) -> {
            return o1.length() - o2.length();
        });

        System.out.println(Arrays.toString(arr));
    }
}
