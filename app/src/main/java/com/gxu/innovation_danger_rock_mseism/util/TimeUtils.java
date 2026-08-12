package com.gxu.innovation_danger_rock_mseism.util;

import java.text.SimpleDateFormat;

public class TimeUtils {

    /**
     * 解析MSeism的时间戳，根据boolean(ms)来判断是否需要解析到毫秒位。
     * 用于把时间戳解析成常见的如“2021年6月23日 11:59:29.222”形式的字符串
     * @param timestamp 时间戳
     * @param ms 是否需要解析到毫秒位
     * @return 解析后的字符串
     */
    public static String formatMSeismTime(long timestamp, boolean ms){
        SimpleDateFormat simpleDateFormat;
        if (ms){
            simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss.SSS");
        }else {
            simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        }
        return simpleDateFormat.format(timestamp);
    }
}
