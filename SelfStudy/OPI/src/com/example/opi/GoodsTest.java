package com.example.opi;

public class GoodsTest {
    public static void main(String[] args) {
        //创建一个数组，用来存储三个商品对象
        Goods[] arr = new Goods[3];
        //创建三个数组对象
        Goods g1 = new Goods("饼干","001",9.9,100);
        Goods g2 = new Goods("小米14pro","002",3999.9,50);
        Goods g3 = new Goods("大米","003",10.5,200);
        //将三个数组对象赋值给数组
        arr[0] = g1;
        arr[1] = g2;
        arr[2] = g3;
        for (int i = 0; i < arr.length; i++) {
            Goods goods = arr[i];
            System.out.println(goods.getId() + "," + goods.getName() +
                    "," + goods.getPrice() + "," + goods.getCount());
        }
    }
}
