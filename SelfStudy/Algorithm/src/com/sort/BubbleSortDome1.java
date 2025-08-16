package com.sort;

//冒泡排序
public class BubbleSortDome1 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 5, 3, 1};
        for (int i = 0; i < arr.length - 1; i++) {
            //-1 因为最后一个元素不需要比较,防止越界
            for (int j = 0; j < arr.length - 1 - i; j++) {
                //-i 因为每轮比较都把最大的元素放到了最后,所以下一轮比较就不需要比较最后一个元素了
                if(arr[j] > arr[j + 1]){
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
