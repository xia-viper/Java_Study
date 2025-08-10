package com.example.opi;
// 1. 定义一个类，Gfriend，属性：姓名，年龄，性别，爱好
// 2. 定义一个测试类，GfriendTest，在main方法中完成如下功能：
//    2.1 定义一个长度为4的数组，用于存储4个女朋友的信息
//    2.2 定义4个女朋友的信息，存储到数组中
//    2.3 计算这4个女朋友的年龄的平均值
//    2.4 统计这4个女朋友中，年龄大于平均值的有几个，并输出她们的基本信息

public class GfriendTest {
    public static void main(String[] args) {
        Gfriend[] arr  =new Gfriend[4];
        Gfriend gf1 = new Gfriend("Lily",18,"女","唱歌");
        Gfriend gf2 = new Gfriend("Lucy",19,"女","跳舞");
        Gfriend gf3 = new Gfriend("Linda",20,"女","rap");
        Gfriend gf4 = new Gfriend("Nana",21,"女","篮球");
        arr[0] = gf1;
        arr[1] = gf2;
        arr[2] = gf3;
        arr[3] = gf4;
        int sum =0;
        for (int i = 0; i < arr.length; i++) {
            Gfriend gf = arr[i];
            sum += gf.getAge();
        }
        double avg = sum * 1.0 / arr.length;
        System.out.println("年龄的平均值为：" + avg);
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            Gfriend gf = arr[i];
            if(gf.getAge() > avg){
                System.out.println("比平均年龄大的是"  + gf.getName() + ",她的基本信息为：" + "姓名" +
                        gf.getName() + ",年龄" + gf.getAge() + ",性别" +
                        gf.getGender() + ",爱好" + gf.getHobby());
//                System.out.println(gf.getName() + "," + gf.getAge() + "," +
//                        gf.getGender() + "," + gf.getHobby());
                count++;
            }
        }
        System.out.println("年龄大于平均值的人数为：" + count);
    }
}
