package org.jeecg.modules.demo.wuyou.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.demo.wuyou.entity.Sitemap;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: sitemap
 * @Author: jeecg-boot
 * @Date:   2024-09-30
 * @Version: V1.0
 */
public interface SitemapMapper extends BaseMapper<Sitemap> {
    public List<Map<String, Object>> selectByCondition(@Param("sqlStr") String var1, @Param("param") Map<String, Object> var2);

    public IPage<Map<String, Object>> selectPageByCondition(Page<Map<String, Object>> var1, @Param("sqlStr") String var2, @Param("param") Map<String, Object> var3);

}
