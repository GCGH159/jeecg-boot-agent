package org.jeecg.modules.demo.wuyou.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.demo.wuyou.entity.WebBarMx;
import org.jeecg.modules.demo.wuyou.service.IWebBarMxService;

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
 * @Description: 网站内容标签
 * @Author: jeecg-boot
 * @Date:   2024-10-11
 * @Version: V1.0
 */
//@Tag="网站内容标签")
@RestController
@RequestMapping("/wuyou/webBarMx")
@Slf4j
public class WebBarMxController extends JeecgController<WebBarMx, IWebBarMxService> {
	@Autowired
	private IWebBarMxService webBarMxService;

	/**
	 * 分页列表查询
	 *
	 * @param webBarMx
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "网站内容标签-分页列表查询")
	//@ApiOperation(value="网站内容标签-分页列表查询", notes="网站内容标签-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<WebBarMx>> queryPageList(WebBarMx webBarMx,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<WebBarMx> queryWrapper = QueryGenerator.initQueryWrapper(webBarMx, req.getParameterMap());
		Page<WebBarMx> page = new Page<WebBarMx>(pageNo, pageSize);
		IPage<WebBarMx> pageList = webBarMxService.page(page, queryWrapper);
		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param webBarMx
	 * @return
	 */
	@AutoLog(value = "网站内容标签-添加")
	//@ApiOperation(value="网站内容标签-添加", notes="网站内容标签-添加")
	@RequiresPermissions("wuyou:web_bar_mx:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody WebBarMx webBarMx) {
		webBarMxService.save(webBarMx);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param webBarMx
	 * @return
	 */
	@AutoLog(value = "网站内容标签-编辑")
	//@ApiOperation(value="网站内容标签-编辑", notes="网站内容标签-编辑")
	@RequiresPermissions("wuyou:web_bar_mx:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody WebBarMx webBarMx) {
		webBarMxService.updateById(webBarMx);
		return Result.OK("编辑成功!");
	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "网站内容标签-通过id删除")
	//@ApiOperation(value="网站内容标签-通过id删除", notes="网站内容标签-通过id删除")
	@RequiresPermissions("wuyou:web_bar_mx:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		webBarMxService.removeById(id);
		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "网站内容标签-批量删除")
	//@ApiOperation(value="网站内容标签-批量删除", notes="网站内容标签-批量删除")
	@RequiresPermissions("wuyou:web_bar_mx:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.webBarMxService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "网站内容标签-通过id查询")
	//@ApiOperation(value="网站内容标签-通过id查询", notes="网站内容标签-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<WebBarMx> queryById(@RequestParam(name="id",required=true) String id) {
		WebBarMx webBarMx = webBarMxService.getById(id);
		if(webBarMx==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(webBarMx);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param webBarMx
    */
    @RequiresPermissions("wuyou:web_bar_mx:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WebBarMx webBarMx) {
        return super.exportXls(request, webBarMx, WebBarMx.class, "网站内容标签");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:web_bar_mx:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WebBarMx.class);
    }

}
