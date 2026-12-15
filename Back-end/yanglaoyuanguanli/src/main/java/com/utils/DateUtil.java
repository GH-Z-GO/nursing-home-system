package com.utils;

import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {


    public static String convertString(Date date,String format){
        if(date == null){
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        return sdf.format(date);
    }
}

/**
 * 将Date对象根据给定格式转换成字符串
 * 即：使用SimpleDateFormat格式化日期并返回字符串
 */