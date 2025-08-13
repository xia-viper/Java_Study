package com.system.exp;

public class SystemDome1 {
    public static void main(String[] args) {
//        //当前虚拟机关闭
//        System.exit(0);
//        System.out.println("hello world");  //不会显示

        //获取当前时间的毫秒值
        long l = System.currentTimeMillis();
        System.out.println(l);  //1755070701794
        System.out.println(l); //1755070722614


        //拷贝数组
        int[] arr1 = {1,2,3,4,5,6,7,8,9,10};
        int[] arr2 = new int[10];
        //拷贝数组
        //参数1：源数组
        //参数2：源数组的起始索引
        //参数3：目标数组
        //参数4：目标数组的起始索引
        //参数5：要拷贝的元素个数
        //如果原数组和目标数组都是基本数据类型，两者的类型必须一模一样，否则报错
        //再拷贝的时候要考虑数组的长度，超出数组长度，也会报错
        System.arraycopy(arr1,0,arr2,4,5);

        for (int i : arr2) {
            System.out.print(i + " ");
        }
    }
}
