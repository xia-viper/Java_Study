package com.Calendar.exp;


import java.util.Calendar;
import java.util.Date;

//Calendar是一个抽象类，不能直接new
public class CalendarDome1 {
    public static void main(String[] args) {
        //1.获取日历对象
        //把时间的纪元，年月日，时分秒，日期，星期都放到一个数组中
        //细节：
        //月份：0~11，如果获取的是0，则代表1月
        //星期： 在老外眼里 星期日是一周的第一天
        Calendar cal = Calendar.getInstance();
        System.out.println(cal);

        Date d = new Date(0L);
        cal.setTime(d);
        System.out.println(cal);

        //public int get(int field)  获取日期某个字段的信息
        //public void set(int field, int value)  修改日历的某个字段信息
        //public void add(int field, int amount)  给某个字段添加/减少指定的值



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
