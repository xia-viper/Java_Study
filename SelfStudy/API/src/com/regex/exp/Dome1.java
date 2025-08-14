package com.regex.exp;

public class Dome1 {
    public static void main(String[] args) {
        String qq = "860880496";
        System.out.println(checkQQ(qq));
    }


    public static boolean checkQQ(String qq){
        //规则：6-20位之间，且0不在开头，全都是数字
        //先判断异常数据
        int len = qq.length();
        if(len<5 || len>15){
            return false;
        }
        if(qq.startsWith("0")){
            return false;
        }
        for(int i=0;i<len;i++){
            char c = qq.charAt(i);
            if(!Character.isDigit(c)){
                return false;
            }
        }
        return true;
    }
}
