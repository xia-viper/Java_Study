package com.sort;

//快速排序
public class FastSort {
    public static void main(String[] args) {
        int[] arr = {6,1,2,7,9,3,4,5,10,8};
        fastsort(arr,0,arr.length-1);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    public static void fastsort(int[] arr,int i, int j){
        int start = i;
        int end =j;
        if(start > end){
            return;
        }
        int baseNumber = arr[i];
        while(start != end){
            //利用end从后往前找，找比基准数小的
            while(true){
                if(end <= start || arr[end] < baseNumber){
                    break;
                }
                end--;
            }
            //利用start从前往后找，找比基准数大的
            while(true){
                if(end <= start || arr[start] > baseNumber){
                    break;
                }
                start++;
            }
            //交换
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        int temp = arr[i];
        arr[i] = arr[start];
        arr[start] = temp;

        //递归
        fastsort(arr,i,start-1);
        fastsort(arr,start+1,j);
    }
}
