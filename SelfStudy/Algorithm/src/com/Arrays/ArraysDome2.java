package com.Arrays;

import java.util.Arrays;
import java.util.Comparator;

//数组排序
//降序
//升序
public class ArraysDome2 {
    public static void main(String[] args) {
        Integer[] arr = {1,2,3,4,5,6,7,8,9,10};
        Arrays.sort(arr,new Comparator<Integer>(){
            @Override
            public int compare(Integer o1, Integer o2) {
                System.out.println("----------");
                System.out.println("01:"+o1);
                System.out.println("02:"+o2);
                return o2 - o1;  //升序    o2 - o1  降序

            }
        });
        System.out.println(Arrays.toString(arr));
    }
}
