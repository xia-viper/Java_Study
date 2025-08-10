package com.example.String;

//把数组元素转化为字符串
public class StringBuilderTest2 {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        String numstr = arrToString(arr);
        System.out.println(numstr);
    }

    public static String arrToString(int[] arr){
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < arr.length; i++) {
            if(i == arr.length - 1){
                sb.append(arr[i]);
            }else{
                sb.append(arr[i]).append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
