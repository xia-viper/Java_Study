package com.Calendar.exp;

import java.util.Calendar;
import java.util.Date;

// 需求：把1970年1月1日，改成2025年8月16日
public class CalendarDome2 {
    public static void main(String[] args) {
        Calendar cal = Calendar.getInstance();
//        System.out.println(cal);

        Date d = new Date(0L);
//
       cal.set(Calendar.YEAR, 2025);
       cal.set(Calendar.MONTH, 7);
       cal.set(Calendar.DAY_OF_MONTH, 16);

        //在Calendar数组中，第一个对象是纪元
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1;  //月份要+1,才能表示真实月份
        int day = cal.get(Calendar.DAY_OF_MONTH);
        int week  = cal.get(Calendar.DAY_OF_WEEK);
        System.out.println(year+","+month+","+day+","+getWeek(week)); //1970.1.1
    }

    //查表法
    //根据星期的数字，获取星期的名称
    public static String getWeek(int index){
        String[] weeks = {"","星期日","星期一","星期二","星期三","星期四","星期五","星期六"};
        return weeks[index];
    }
}
