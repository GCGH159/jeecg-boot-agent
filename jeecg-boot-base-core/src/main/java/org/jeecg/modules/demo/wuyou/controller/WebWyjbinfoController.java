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
import org.jeecg.modules.demo.wuyou.entity.WebWyjbinfo;
import org.jeecg.modules.demo.wuyou.service.IWebWyjbinfoService;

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
 * @Description: offer展示
 * @Author: jeecg-boot
 * @Date:   2024-10-08
 * @Version: V1.0
 */
//@Tag="offer展示")
@RestController
@RequestMapping("/wuyou/webWyjbinfo")
@Slf4j
public class WebWyjbinfoController extends JeecgController<WebWyjbinfo, IWebWyjbinfoService> {
	@Autowired
	private IWebWyjbinfoService webWyjbinfoService;

	/**
	 * 分页列表查询
	 *
	 * @param webWyjbinfo
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "offer展示-分页列表查询")
	//@ApiOperation(value="offer展示-分页列表查询", notes="offer展示-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<WebWyjbinfo>> queryPageList(WebWyjbinfo webWyjbinfo,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<WebWyjbinfo> queryWrapper = QueryGenerator.initQueryWrapper(webWyjbinfo, req.getParameterMap());
		Page<WebWyjbinfo> page = new Page<WebWyjbinfo>(pageNo, pageSize);
		IPage<WebWyjbinfo> pageList = webWyjbinfoService.page(page, queryWrapper);
		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param webWyjbinfo
	 * @return
	 */
	@AutoLog(value = "offer展示-添加")
	//@ApiOperation(value="offer展示-添加", notes="offer展示-添加")
	@RequiresPermissions("wuyou:web_wyjbinfo:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody WebWyjbinfo webWyjbinfo) {
		webWyjbinfoService.save(webWyjbinfo);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param webWyjbinfo
	 * @return
	 */
	@AutoLog(value = "offer展示-编辑")
	//@ApiOperation(value="offer展示-编辑", notes="offer展示-编辑")
	@RequiresPermissions("wuyou:web_wyjbinfo:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody WebWyjbinfo webWyjbinfo) {
		webWyjbinfoService.updateById(webWyjbinfo);
		return Result.OK("编辑成功!");
	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "offer展示-通过id删除")
	//@ApiOperation(value="offer展示-通过id删除", notes="offer展示-通过id删除")
	@RequiresPermissions("wuyou:web_wyjbinfo:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		webWyjbinfoService.removeById(id);
		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "offer展示-批量删除")
	//@ApiOperation(value="offer展示-批量删除", notes="offer展示-批量删除")
	@RequiresPermissions("wuyou:web_wyjbinfo:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.webWyjbinfoService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "offer展示-通过id查询")
	//@ApiOperation(value="offer展示-通过id查询", notes="offer展示-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<WebWyjbinfo> queryById(@RequestParam(name="id",required=true) String id) {
		WebWyjbinfo webWyjbinfo = webWyjbinfoService.getById(id);
		if(webWyjbinfo==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(webWyjbinfo);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param webWyjbinfo
    */
    @RequiresPermissions("wuyou:web_wyjbinfo:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WebWyjbinfo webWyjbinfo) {
        return super.exportXls(request, webWyjbinfo, WebWyjbinfo.class, "offer展示");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:web_wyjbinfo:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WebWyjbinfo.class);
    }

}
