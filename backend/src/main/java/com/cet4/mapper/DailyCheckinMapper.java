package com.cet4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cet4.entity.DailyCheckin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

/**
 * 每日打卡Mapper
 */
@Mapper
public interface DailyCheckinMapper extends BaseMapper<DailyCheckin> {
    
    /**
     * 获取用户某月打卡记录
     */
    @Select("SELECT * FROM daily_checkin WHERE user_id = #{userId} AND checkin_date BETWEEN #{start} AND #{end} ORDER BY checkin_date")
    List<DailyCheckin> selectByMonth(@Param("userId") Long userId, @Param("start") LocalDate start, @Param("end") LocalDate end);
    
    /**
     * 获取用户今日打卡
     */
    @Select("SELECT * FROM daily_checkin WHERE user_id = #{userId} AND checkin_date = #{date}")
    DailyCheckin selectByUserAndDate(@Param("userId") Long userId, @Param("date") LocalDate date);
}
