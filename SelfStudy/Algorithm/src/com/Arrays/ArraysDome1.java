package com.Arrays;

import java.util.Arrays;

public class ArraysDome1 {
    public static void main(String[] args) {
        //toString把数组编程字符串
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println(Arrays.toString(arr));

        //binarySearch二分查找
        //如果查找的元素存在，返回索引值
        //如果查找的元素不存在，返回插入点-1
        System.out.println(Arrays.binarySearch(arr, 5));
        System.out.println(Arrays.binarySearch(arr, 9));
        System.out.println(Arrays.binarySearch(arr, 20));
        System.out.println("-----------------------");

        //copyOf数组复制
        //参数1：要复制的数组
        //参数2：要复制的长度
        //如果要复制的长度大于数组的长度，用0填充
        //如果要复制的长度小于数组的长度，截取数组
        //如果要复制的长度等于数组的长度，返回原数组
        int[] arr1 = Arrays.copyOf(arr, 5);
        int[] arr2 = Arrays.copyOf(arr, 20);
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
        System.out.println("-----------------------");
        //copeOfRange数组复制
        //参数1：要复制的数组
        //参数2：要复制的起始索引
        //参数3：要复制的结束索引
        //注意：包含起始索引，不包含结束索引
        int[] arr3 = Arrays.copyOfRange(arr, 0, 5); //包头不包尾，包左不包右
        System.out.println(Arrays.toString(arr3));

        //fill数组填充
        //参数1：要填充的数组
        //参数2：要填充的值
        Arrays.fill(arr, 100);
        System.out.println(Arrays.toString(arr));
        System.out.println("-----------------------");

        //sort数组排序
        int[] arr5 ={56,28,3,71,100,5,8};
        Arrays.sort(arr5);
        System.out.println(Arrays.toString(arr5));
    }
}