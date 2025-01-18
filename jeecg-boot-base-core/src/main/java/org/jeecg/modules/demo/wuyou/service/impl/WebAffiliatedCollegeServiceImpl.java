package org.jeecg.modules.demo.wuyou.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.jeecg.modules.demo.wuyou.entity.WebAffiliatedCollege;
import org.jeecg.modules.demo.wuyou.mapper.WebAffiliatedCollegeMapper;
import org.jeecg.modules.demo.wuyou.service.IWebAffiliatedCollegeService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 所属学院
 * @Author: jeecg-boot
 * @Date:   2024-10-10
 * @Version: V1.0
 */
@Service
public class WebAffiliatedCollegeServiceImpl extends ServiceImpl<WebAffiliatedCollegeMapper, WebAffiliatedCollege> implements IWebAffiliatedCollegeService {

    @Override
    public IPage<WebAffiliatedCollege> getFieldSelect(Page<WebAffiliatedCollege> page, QueryWrapper<WebAffiliatedCollege> queryWrapper) {
        return this.getBaseMapper().selectPage(page, queryWrapper);
    }
}
