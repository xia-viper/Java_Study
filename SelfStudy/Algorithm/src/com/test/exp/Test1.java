package com.test.exp;

import java.util.Arrays;
import java.util.Comparator;
//数组排序
public class Test1 {
    public static void main(String[] args) {
        Girlfriend g1 = new Girlfriend("lisa",18,1.64);
        Girlfriend g2 = new Girlfriend("Mona",20,1.72);
        Girlfriend g3 = new Girlfriend("Selinda",20,1.7);
        Girlfriend g4 = new Girlfriend("lili",20,1.7);

        Girlfriend[] gf = {g1,g2,g3};
        //利用Arrays的sort方法对数组进行排序
        //排序规则：先按年龄排序，年龄相同按身高排序，身高相同按姓名排序
        Arrays.sort(gf,new Comparator<Girlfriend>(){
            @Override
            public int compare(Girlfriend o1, Girlfriend o2) {
                double temp = o1.getAge() - o2.getAge();
                temp = temp == 0 ? o1.getHeight() - o2.getHeight() : temp;
                temp = temp == 0 ? o1.getName().compareTo(o2.getName()) : temp;
                return (int)temp > 0 ? 1 : -1;
            }
        });
        //打印排序后的数组，记得要重写toString方法，要不然打印的是地址值
        System.out.println(Arrays.toString(gf));
    }
}

