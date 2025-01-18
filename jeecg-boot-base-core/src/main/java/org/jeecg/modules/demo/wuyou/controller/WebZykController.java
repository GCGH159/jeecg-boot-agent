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
import org.jeecg.modules.demo.wuyou.entity.WebZyk;
import org.jeecg.modules.demo.wuyou.service.IWebZykService;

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
 * @Description: 专业内容
 * @Author: jeecg-boot
 * @Date:   2024-10-10
 * @Version: V1.0
 */
//@Tag="专业内容")
@RestController
@RequestMapping("/wuyou/webZyk")
@Slf4j
public class WebZykController extends JeecgController<WebZyk, IWebZykService> {
	@Autowired
	private IWebZykService webZykService;

	/**
	 * 分页列表查询
	 *
	 * @param webZyk
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "专业内容-分页列表查询")
	//@ApiOperation(value="专业内容-分页列表查询", notes="专业内容-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<WebZyk>> queryPageList(WebZyk webZyk,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<WebZyk> queryWrapper = QueryGenerator.initQueryWrapper(webZyk, req.getParameterMap());
		Page<WebZyk> page = new Page<WebZyk>(pageNo, pageSize);
		IPage<WebZyk> pageList = webZykService.page(page, queryWrapper);
		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param webZyk
	 * @return
	 */
	@AutoLog(value = "专业内容-添加")
	//@ApiOperation(value="专业内容-添加", notes="专业内容-添加")
	@RequiresPermissions("wuyou:web_zyk:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody WebZyk webZyk) {
		webZykService.save(webZyk);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param webZyk
	 * @return
	 */
	@AutoLog(value = "专业内容-编辑")
	//@ApiOperation(value="专业内容-编辑", notes="专业内容-编辑")
	@RequiresPermissions("wuyou:web_zyk:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody WebZyk webZyk) {
		webZykService.updateById(webZyk);
		return Result.OK("编辑成功!");
	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "专业内容-通过id删除")
	//@ApiOperation(value="专业内容-通过id删除", notes="专业内容-通过id删除")
	@RequiresPermissions("wuyou:web_zyk:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		webZykService.removeById(id);
		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "专业内容-批量删除")
	//@ApiOperation(value="专业内容-批量删除", notes="专业内容-批量删除")
	@RequiresPermissions("wuyou:web_zyk:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.webZykService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "专业内容-通过id查询")
	//@ApiOperation(value="专业内容-通过id查询", notes="专业内容-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<WebZyk> queryById(@RequestParam(name="id",required=true) String id) {
		WebZyk webZyk = webZykService.getById(id);
		if(webZyk==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(webZyk);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param webZyk
    */
    @RequiresPermissions("wuyou:web_zyk:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WebZyk webZyk) {
        return super.exportXls(request, webZyk, WebZyk.class, "专业内容");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:web_zyk:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WebZyk.class);
    }

}
