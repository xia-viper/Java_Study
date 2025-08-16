package com.zhengze;

import java.time.ZoneId;
import java.util.Set;

public class ZoneidDome1 {
    public static void main(String[] args) {

        Set<String> zoneIds = ZoneId.getAvailableZoneIds();
        System.out.println(zoneIds);
        System.out.println(zoneIds.size()); //java中有603个时区

        //获得当前地区的默认时区
        ZoneId defaultZone = ZoneId.systemDefault();
        System.out.println(defaultZone); //Asia/Shanghai

        //获得指定的时区
        ZoneId zoneId = ZoneId.of("SystemV/AST4ADT");
        System.out.println(zoneId);
    }
}
