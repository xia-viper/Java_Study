package com.example.opi;

public class Phone2Test {
    public static void main(String[] args) {
        Phone2[] arr = new Phone2[3];
        Phone2 p1 = new Phone2("小米",2499,"white");
        Phone2 p2 = new Phone2("Apple",8999,"black");
        Phone2 p3 =new Phone2("OPPO",2499,"dark purple");
        arr[0] = p1;
        arr[1] = p2;
        arr[2] = p3;

        int sum =0;
        for (int i = 0; i < arr.length; i++) {
            Phone2 p = arr[i];
            sum += p.getPrice();
        }
        System.out.println("三部手机的价格总和为：" + sum);
        double avg = sum * 1.0 /  arr.length;
        System.out.println("三部手机的价格平均值为：" + avg);
    }
}
