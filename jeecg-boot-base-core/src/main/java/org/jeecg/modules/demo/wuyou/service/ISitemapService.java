package org.jeecg.modules.demo.wuyou.service;

import org.jeecg.modules.demo.wuyou.entity.Sitemap;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description: sitemap
 * @Author: jeecg-boot
 * @Date:   2024-09-30
 * @Version: V1.0
 */
public interface ISitemapService extends IService<Sitemap> {
    public String getSitemap();
    public void generateAndCacheSitemap();

    public HashMap<String, List<Map<String, Object>>> getSelectMap();
    public Boolean getHttpStatus(String Json);

    public List<Map<String, Object>> GetByCondition(String sqlStr, Map<String, Object> param);
}
