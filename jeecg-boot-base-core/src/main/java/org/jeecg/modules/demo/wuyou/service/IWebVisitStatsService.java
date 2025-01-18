package org.jeecg.modules.demo.wuyou.service;

import org.jeecg.modules.demo.wuyou.entity.WebVisitStats;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: web_visit_stats
 * @Author: jeecg-boot
 * @Date:   2024-10-11
 * @Version: V1.0
 */
public interface IWebVisitStatsService extends IService<WebVisitStats> {
    public void recordVisit(WebVisitStats clientType)throws Exception;
}
