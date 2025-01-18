package org.jeecg.modules.demo.wuyou.api;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.jeecg.common.util.IpUtils;
import org.jeecg.config.shiro.IgnoreAuth;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.demo.wuyou.entity.WebVisitStats;
import org.jeecg.modules.demo.wuyou.service.IWebVisitStatsService;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import com.alibaba.fastjson.JSON;


import org.jeecg.common.aspect.annotation.AutoLog;
import org.apache.shiro.authz.annotation.RequiresPermissions;

 /**

 * @Description: web_visit_stats
 * @Author: ONE
 * @Date:   2024-10-11
 * @Version: V1.0
 */
//@Tag="web_visit_stats-APi服务")
@RestController
@RequestMapping("/api/wuyou/webVisitStats")
@Slf4j
public class WebVisitStatsControllerApi extends JeecgController<WebVisitStats, IWebVisitStatsService> {
	@Autowired
	private IWebVisitStatsService webVisitStatsService;

	/**
	 * 分页列表查询
	 *
	 * @param webVisitStats
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "web_visit_stats-分页列表查询")
	//@ApiOperation(value="web_visit_stats-分页列表查询", notes="web_visit_stats-分页列表查询")
	@GetMapping(value = "/list")
	@IgnoreAuth
	public Result<IPage<WebVisitStats>> queryPageList(WebVisitStats webVisitStats,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<WebVisitStats> queryWrapper = QueryGenerator.initQueryWrapper(webVisitStats, req.getParameterMap());
		Page<WebVisitStats> page = new Page<WebVisitStats>(pageNo, pageSize);
		IPage<WebVisitStats> pageList = webVisitStatsService.page(page, queryWrapper);
		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param webVisitStats
	 * @return
	 */
	@AutoLog(value = "web_visit_stats-添加")
	//@ApiOperation(value="web_visit_stats-添加", notes="web_visit_stats-添加")
	@PostMapping(value = "/add")
	@IgnoreAuth
	public Result<String> add(@RequestBody WebVisitStats webVisitStats,HttpServletRequest httpServletRequest) throws Exception {

		webVisitStats.setIp(IpUtils.getIpAddr(httpServletRequest));
		String userAgent = httpServletRequest.getHeader("User-Agent").toLowerCase();
		if (userAgent.contains("mobile")) {
			webVisitStats.setClientType("mobile");
		} else {
			webVisitStats.setClientType("desktop");
		}
//		webVisitStats.setClientType(httpServletRequest.getContentType());
		webVisitStats.setReferer(httpServletRequest.getHeader("Referer") != null ? httpServletRequest.getHeader("Referer") : "No referer found");
		webVisitStatsService.recordVisit(webVisitStats);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param webVisitStats
	 * @return
	 */
	@AutoLog(value = "web_visit_stats-编辑")
	//@ApiOperation(value="web_visit_stats-编辑", notes="web_visit_stats-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	@IgnoreAuth
	public Result<String> edit(@RequestBody WebVisitStats webVisitStats) {
		webVisitStatsService.updateById(webVisitStats);

		return Result.OK("编辑成功!");

	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "web_visit_stats-通过id删除")
	//@ApiOperation(value="web_visit_stats-通过id删除", notes="web_visit_stats-通过id删除")
	@DeleteMapping(value = "/delete")

	@IgnoreAuth
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		webVisitStatsService.removeById(id);

		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "web_visit_stats-批量删除")
	//@ApiOperation(value="web_visit_stats-批量删除", notes="web_visit_stats-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.webVisitStatsService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "web_visit_stats-通过id查询")
	//@ApiOperation(value="web_visit_stats-通过id查询", notes="web_visit_stats-通过id查询")
	@GetMapping(value = "/queryById")
	@IgnoreAuth
	public Result<WebVisitStats> queryById(@RequestParam(name="id",required=true) String id) {
		WebVisitStats webVisitStats = webVisitStatsService.getById(id);
		if(webVisitStats==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(webVisitStats);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param webVisitStats
    */
    @RequiresPermissions("wuyou:web_visit_stats:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WebVisitStats webVisitStats) {
        return super.exportXls(request, webVisitStats, WebVisitStats.class, "web_visit_stats");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:web_visit_stats:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WebVisitStats.class);
    }

}
