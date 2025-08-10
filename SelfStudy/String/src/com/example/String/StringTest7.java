package com.example.String;

//手机号屏蔽
public class StringTest7 {
    public static void main(String[] args) {
        String phoneNumber = "19856109773";
        //学会使用substring()
        String start = phoneNumber.substring(0,3);
        String end = phoneNumber.substring(7);
        String result = start + "****" + end;
        System.out.println(result);
    }
}
