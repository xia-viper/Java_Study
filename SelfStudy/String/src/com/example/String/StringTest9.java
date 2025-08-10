package com.example.String;

public class StringTest9 {
    public static void main(String[] args) {
        String talk = "你玩的真好，以后不要再玩了，TMD,MLGB";
        //定义一个敏感词库
        String[] arr = {"SB","TMD","CNM","MLGB"};
        for (int i = 0; i < arr.length; i++) {
            talk = talk.replace(arr[i],"***");
        }
//        String result = talk.replace("TMD","***");
        System.out.println(talk);
    }
}
