package com.date.exp;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDome4 {
    public static void main(String[] args) throws ParseException {
        String start = "2025年11月11日 0:0:0";
        String end = "2025年11月11日 0:10:00";
        String order = "2025年11月11日 0:05:00";

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        Date startD = sdf.parse(start);
        Date endD = sdf.parse(end);
        Date orderD = sdf.parse(order);
        //获取时间毫秒值
        long startT = startD.getTime();
        long endT = endD.getTime();
        long orderT = orderD.getTime();
        //判断秒杀活动是否在进行中
        if (orderT >= startT && orderT <= endT) {
            System.out.println("秒杀活动参加成功");
        } else {
            System.out.println("秒杀活动参加失败");
        }
    }
}