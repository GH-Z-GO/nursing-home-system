
package com.utils;

import org.apache.commons.lang3.StringUtils;

import com.entity.EIException;

/**
 * SQL过滤
 */
public class SQLFilter {

    /**
     * SQL注入过滤
     * @param str  待验证的字符串
     */
    public static String sqlInject(String str){
        if(StringUtils.isBlank(str)){
            return null;
        }
        //去掉'|"|;|\字符
        str = StringUtils.replace(str, "'", "");
        str = StringUtils.replace(str, "\"", "");
        str = StringUtils.replace(str, ";", "");
        str = StringUtils.replace(str, "\\", "");

        //转换成小写
        str = str.toLowerCase();

        //非法字符
        String[] keywords = {"master", "truncate", "insert", "select", "delete", "update", "declare", "alter", "drop"};

        //判断是否包含非法字符
        for(String keyword : keywords){
            if(str.indexOf(keyword) != -1){
                throw new EIException("包含非法字符");
            }
        }

        return str;
    }
}


/**
 * 该函数是一个静态方法，用于过滤待验证字符串中的SQL注入风险字符。具体实现步骤如下：
 * 首先判断待验证字符串是否为空，如果为空则返回null。
 * 去掉字符串中的单引号、双引号、分号和反斜杠字符。
 * 将字符串转换为小写。
 * 定义一个包含非法字符的数组，判断字符串中是否包含这些非法字符，如果包含则抛出异常。
 * 如果字符串通过以上验证，则返回过滤后的字符串。
 */