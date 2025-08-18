package com.Map.exp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class MapTest1 {
    public static void main(String[] args) {
        //先让同学投票
        String[] arr = {"A","B","C","D" };

        ArrayList<String> list = new ArrayList<>();
        Random r =  new Random();
        //80人投票,把投票结果储存起来
        for (int i = 0; i < 80; i++) {
            int index = r.nextInt(arr.length);
            list.add(arr[index]);
        }

        HashMap<String, Integer> hm = new HashMap<>();
        for (String name : list) {
            if(hm.containsKey(name) ){
                int count = hm.get(name);
                count++;
                hm.put(name,count);
            }else{
                hm.put(name,1);
            }
        }
        System.out.println(hm);

        //求最大值
        int max = 0;
        for (String name : hm.keySet()) {
            int count = hm.get(name);
            if(count > max){
                max = count;
            }
        }
        System.out.println( "最大值为：" + max);
        for (String name : hm.keySet()) {
            int count = hm.get(name);
            if(count == max){
                System.out.println(name + "的投票数为：" + max);
            }
        }
    }
}
