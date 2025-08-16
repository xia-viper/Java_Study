package com.Package.exp;

public class Test3 {
    public static void main(String[] args) {
        int number = 6;
        String str = toBinaryString(number);
        System.out.println(str);
    }

    public static String toBinaryString(int number){
        StringBuilder sb = new StringBuilder();
        while(true){
            if(number == 0){
                break;
            }
            int remainder = number % 2;
            sb.insert(0,remainder);  //在索引为0的位置插入remainder,不能使用append()方法，否则结果会反转
            number = number / 2;
        }
        return sb.toString();
    }
}
