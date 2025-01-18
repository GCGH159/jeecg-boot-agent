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
import org.jeecg.modules.demo.wuyou.entity.WebCompany;
import org.jeecg.modules.demo.wuyou.service.IWebCompanyService;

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
 * @Description: 公司
 * @Author: jeecg-boot
 * @Date:   2024-10-09
 * @Version: V1.0
 */
//@Tag="公司")
@RestController
@RequestMapping("/wuyou/webCompany")
@Slf4j
public class WebCompanyController extends JeecgController<WebCompany, IWebCompanyService> {
	@Autowired
	private IWebCompanyService webCompanyService;

	/**
	 * 分页列表查询
	 *
	 * @param webCompany
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "公司-分页列表查询")
	//@ApiOperation(value="公司-分页列表查询", notes="公司-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<WebCompany>> queryPageList(WebCompany webCompany,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<WebCompany> queryWrapper = QueryGenerator.initQueryWrapper(webCompany, req.getParameterMap());
		Page<WebCompany> page = new Page<WebCompany>(pageNo, pageSize);
		IPage<WebCompany> pageList = webCompanyService.page(page, queryWrapper);
		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param webCompany
	 * @return
	 */
	@AutoLog(value = "公司-添加")
	//@ApiOperation(value="公司-添加", notes="公司-添加")
	@RequiresPermissions("wuyou:web_company:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody WebCompany webCompany) {
		webCompanyService.save(webCompany);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param webCompany
	 * @return
	 */
	@AutoLog(value = "公司-编辑")
	//@ApiOperation(value="公司-编辑", notes="公司-编辑")
	@RequiresPermissions("wuyou:web_company:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody WebCompany webCompany) {
		webCompanyService.updateById(webCompany);
		return Result.OK("编辑成功!");
	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "公司-通过id删除")
	//@ApiOperation(value="公司-通过id删除", notes="公司-通过id删除")
	@RequiresPermissions("wuyou:web_company:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		webCompanyService.removeById(id);
		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "公司-批量删除")
	//@ApiOperation(value="公司-批量删除", notes="公司-批量删除")
	@RequiresPermissions("wuyou:web_company:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.webCompanyService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "公司-通过id查询")
	//@ApiOperation(value="公司-通过id查询", notes="公司-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<WebCompany> queryById(@RequestParam(name="id",required=true) String id) {
		WebCompany webCompany = webCompanyService.getById(id);
		if(webCompany==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(webCompany);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param webCompany
    */
    @RequiresPermissions("wuyou:web_company:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WebCompany webCompany) {
        return super.exportXls(request, webCompany, WebCompany.class, "公司");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:web_company:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WebCompany.class);
    }

}
