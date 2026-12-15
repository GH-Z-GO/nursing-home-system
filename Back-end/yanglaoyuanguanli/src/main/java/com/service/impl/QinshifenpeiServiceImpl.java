package com.service.impl;

import com.utils.StringUtil;
import com.service.DictionaryService;
//import com.utils.ClazzDiff;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.lang.reflect.Field;
import java.util.*;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.web.context.ContextLoader;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import org.springframework.lang.Nullable;
import org.springframework.util.Assert;
import com.dao.QinshifenpeiDao;
import com.entity.QinshifenpeiEntity;
import com.service.QinshifenpeiService;
import com.entity.view.QinshifenpeiView;

/**
 * 寝室分配信息
 * 服务实现类
 * 该类继承了ServiceImpl，实现了QinshifenpeiService接口，
 * 用于处理与寝室分配信息相关的业务逻辑。
 */
@Service("qinshifenpeiService")
@Transactional

public class QinshifenpeiServiceImpl extends ServiceImpl<QinshifenpeiDao, QinshifenpeiEntity> implements QinshifenpeiService {

    @Override
    public PageUtils queryPage(Map<String,Object> params) {
        // 创建Page对象，用于存储分页数据和分页参数
        Page<QinshifenpeiView> page =new Query<QinshifenpeiView>(params).getPage();
        // 调用Mapper接口查询满足条件的寝室分配信息列表，并设置到Page对象中
        page.setRecords(baseMapper.selectListView(page,params));
        // 返回PageUtils对象，其中包含分页数据和分页信息
        return new PageUtils(page);
    }


}
