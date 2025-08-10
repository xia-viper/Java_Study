package com.example.String;

//遍历数组，把数组拼接成字符串
public class StringTest4 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        String str = arrToString(arr);
        System.out.println(str);
    }

    //遍历数组，把数组拼接成字符串
    public static String arrToString(int[] arr){
        if(arr == null){
            return "";
        }
        if(arr.length == 0){
            return "[]";
        }
        String result = "[";
        for (int i = 0; i < arr.length; i++) {
            if(i == arr.length - 1){
                result += arr[i];
            }else{
                result = result + arr[i] + ",";
            }

        }
        result += "]";
        return result;
    }

}
