package org.jeecg.modules.demo.wuyou.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.demo.wuyou.entity.WebAffiliatedCollege;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 所属学院
 * @Author: jeecg-boot
 * @Date:   2024-10-10
 * @Version: V1.0
 */
public interface IWebAffiliatedCollegeService extends IService<WebAffiliatedCollege> {
    IPage<WebAffiliatedCollege> getFieldSelect(Page<WebAffiliatedCollege> page, QueryWrapper<WebAffiliatedCollege> queryWrapper);

}
