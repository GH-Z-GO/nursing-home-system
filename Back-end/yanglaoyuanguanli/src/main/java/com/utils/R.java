package com.utils;

import java.util.HashMap;
import java.util.Map;

/**
 * 返回数据
 */
/**
 * R类继承自HashMap，用于构建返回结果的对象，方便快捷地设置返回码和消息。
 * 通常用于API接口的返回数据结构，简化返回数据的构建过程。
 */
public class R extends HashMap<String, Object> {
    private static final long serialVersionUID = 1L;

    /**
     * 默认构造函数，初始化返回码为0。
     * 表示操作成功或默认状态。
     */
    /**
     * 构造一个默认的成功响应对象，状态码为0。
     */
    public R() {
        super.put("code", 0);
        super.put("msg", "成功！");
    }

    /**
     * 构造一个错误返回对象。
     * 默认错误码为500，错误消息为"未知异常，请联系管理员"。
     *
     * @return R对象，已设置错误码和错误消息。
     */
    public static R error() {
        return error(500, "未知异常，请联系管理员");
    }

    /**
     * 构造一个错误返回对象，指定错误消息。
     * 错误码默认为500。
     *
     * @param msg 错误消息。
     * @return R对象，已设置错误码和错误消息。
     */
    public static R error(String msg) {
        return error(500, msg);
    }

    /**
     * 构造一个错误返回对象，指定错误码和错误消息。
     *
     * @param code 错误码。
     * @param msg 错误消息。
     * @return R对象，已设置错误码和错误消息。
     */
    public static R error(int code, String msg) {
        R r = new R();
        r.put("code", code);
        r.put("msg", msg);
        return r;
    }

    /**
     * 构造一个成功返回对象，可选的成功消息。
     *
     * @param msg 成功消息。
     * @return R对象，已设置成功消息。
     */
    public static R ok(String msg) {
        R r = new R();
        r.put("msg", msg);
        return r;
    }

    /**
     * 构造一个带有数据的成功响应对象。
     *
     * @param data 数据
     * @return 成功响应对象
     */
    public static R ok(Object data) {
        R r = new R();
        r.put("data", data);
        return r;
    }

    /**
     * 构造一个空的成功响应对象。
     *
     * @return 成功响应对象
     */
    public static R ok() {
        return new R();
    }


    /*
    */
/**
     * 构造一个成功返回对象，包含一个Map数据。
     *
     * @param map 包含成功数据的Map。
     * @return R对象，已设置成功数据。
     */
/*

    public static R ok(Map<String, Object> map) {
        R r = new R();
        r.putAll(map);
        return r;
    }

    */
/**
     * 构造一个空的成功返回对象。
     *
     * @return R对象，表示操作成功但无额外数据。
     *//*

    public static R ok() {
        return new R();
    }
*/

    /**
     * 重写put方法，允许链式调用。
     *
     * @param key 键。
     * @param value 值。
     * @return 当前R对象，允许链式设置多个键值对。
     */
    public R put(String key, Object value) {
        super.put(key, value);
        return this;
    }
}
