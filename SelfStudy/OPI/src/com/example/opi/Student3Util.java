package com.example.opi;

import java.util.ArrayList;

//定义一个学生工具类
public class Student3Util {
    private Student3Util(){

    }
    //定义一个方法，用来获取学生集合中最大的年龄
    public static int getMaxAge(ArrayList<Student3> list){
        int max = list.get(0).getAge();
        for (int i = 1; i < list.size(); i++) {
            //创建一个临时变量来存储当前元素的年龄，比直接使用list.get(i).getAge()的效率高
            int tempAge = list.get(i).getAge();
            if(tempAge > max){
                max = tempAge;
            }
        }
        return max;
    }
}
