package com.utils;

import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.baomidou.mybatisplus.plugins.Page;

/**
 * 查询参数的封装类，扩展自LinkedHashMap，提供分页和排序功能。
 * @param <T> 泛型参数，表示分页对象的类型。
 */
public class Query<T> extends LinkedHashMap<String, Object> {
    private static final long serialVersionUID = 1L;

    /**
     * mybatis-plus的分页对象，用于存储分页信息。
     */
    private Page<T> page;

    /**
     * 当前页码，默认为1。
     */
    private int currPage = 1;

    /**
     * 每页的条数，默认为10。
     */
    private int limit = 10;

    /**
     * 构造函数，根据JQPageInfo对象初始化查询参数。
     * @param pageInfo JQPageInfo对象，包含分页和排序信息。
     */
    public Query(JQPageInfo pageInfo) {
        // 根据pageInfo设置当前页码和每页条数
        // 分页参数
        if(pageInfo.getPage()!= null){
            currPage = pageInfo.getPage();
        }
        if(pageInfo.getLimit()!= null){
            limit = pageInfo.getLimit();
        }

        // 防止SQL注入，对排序字段和顺序进行过滤
        // 防止SQL注入（因为sidx、order是通过拼接SQL实现排序的，会有SQL注入风险）
        String sidx = SQLFilter.sqlInject(pageInfo.getSidx());
        String order = SQLFilter.sqlInject(pageInfo.getOrder());

        // 初始化mybatis-plus的分页对象
        //mybatis-plus分页
        this.page = new Page<>(currPage, limit);

        // 设置排序信息
        // 排序
        if(StringUtils.isNotBlank(sidx) && StringUtils.isNotBlank(order)){
            this.page.setOrderByField(sidx);
            this.page.setAsc("ASC".equalsIgnoreCase(order));
        }
    }

    /**
     * 构造函数，根据Map对象初始化查询参数。
     * @param params 包含查询参数的Map对象，其中可能包含分页信息。
     */
    public Query(Map<String, Object> params){
        // 将params中的所有元素复制到当前对象中
        this.putAll(params);

        // 从params中提取分页信息
        // 分页参数
        if(params.get("page") != null){
            currPage = Integer.parseInt(String.valueOf(params.get("page")));
        }
        if(params.get("limit") != null){
            limit = Integer.parseInt(String.valueOf(params.get("limit")));
        }

        // 计算并设置分页参数
        this.put("offset", (currPage - 1) * limit);
        this.put("page", currPage);
        this.put("limit", limit);

        // 从params中提取并处理排序信息，防止SQL注入
        // 防止SQL注入（因为sidx、order是通过拼接SQL实现排序的，会有SQL注入风险）
        String sidx = SQLFilter.sqlInject((String)params.get("sidx"));
        String order = SQLFilter.sqlInject((String)params.get("order"));
        this.put("sidx", sidx);
        this.put("order", order);

        // 初始化mybatis-plus的分页对象
        //mybatis-plus分页
        this.page = new Page<>(currPage, limit);

        // 设置排序信息
        // 排序
        if(StringUtils.isNotBlank(sidx) && StringUtils.isNotBlank(order)){
            this.page.setOrderByField(sidx);
            this.page.setAsc("ASC".equalsIgnoreCase(order));
        }
    }

    /**
     * 获取mybatis-plus的分页对象。
     * @return 分页对象。
     */
    public Page<T> getPage() {
        return page;
    }

    /**
     * 获取当前页码。
     * @return 当前页码。
     */
    public int getCurrPage() {
        return currPage;
    }

    /**
     * 获取每页的条数。
     * @return 每页的条数。
     */
    public int getLimit() {
        return limit;
    }
}
