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
import org.jeecg.modules.demo.wuyou.entity.WebTeam;
import org.jeecg.modules.demo.wuyou.service.IWebTeamService;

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
 * @Description: web顾问团队标签
 * @Author: jeecg-boot
 * @Date:   2024-10-08
 * @Version: V1.0
 */
//@Tag="web顾问团队标签")
@RestController
@RequestMapping("/wuyou/webTeam")
@Slf4j
public class WebTeamController extends JeecgController<WebTeam, IWebTeamService> {
	@Autowired
	private IWebTeamService webTeamService;

	/**
	 * 分页列表查询
	 *
	 * @param webTeam
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "web顾问团队标签-分页列表查询")
	//@ApiOperation(value="web顾问团队标签-分页列表查询", notes="web顾问团队标签-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<WebTeam>> queryPageList(WebTeam webTeam,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<WebTeam> queryWrapper = QueryGenerator.initQueryWrapper(webTeam, req.getParameterMap());
		Page<WebTeam> page = new Page<WebTeam>(pageNo, pageSize);
		IPage<WebTeam> pageList = webTeamService.page(page, queryWrapper);
		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param webTeam
	 * @return
	 */
	@AutoLog(value = "web顾问团队标签-添加")
	//@ApiOperation(value="web顾问团队标签-添加", notes="web顾问团队标签-添加")
	@RequiresPermissions("wuyou:web_team:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody WebTeam webTeam) {
		webTeamService.save(webTeam);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param webTeam
	 * @return
	 */
	@AutoLog(value = "web顾问团队标签-编辑")
	//@ApiOperation(value="web顾问团队标签-编辑", notes="web顾问团队标签-编辑")
	@RequiresPermissions("wuyou:web_team:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody WebTeam webTeam) {
		webTeamService.updateById(webTeam);
		return Result.OK("编辑成功!");
	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "web顾问团队标签-通过id删除")
	//@ApiOperation(value="web顾问团队标签-通过id删除", notes="web顾问团队标签-通过id删除")
	@RequiresPermissions("wuyou:web_team:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		webTeamService.removeById(id);
		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "web顾问团队标签-批量删除")
	//@ApiOperation(value="web顾问团队标签-批量删除", notes="web顾问团队标签-批量删除")
	@RequiresPermissions("wuyou:web_team:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.webTeamService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "web顾问团队标签-通过id查询")
	//@ApiOperation(value="web顾问团队标签-通过id查询", notes="web顾问团队标签-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<WebTeam> queryById(@RequestParam(name="id",required=true) String id) {
		WebTeam webTeam = webTeamService.getById(id);
		if(webTeam==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(webTeam);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param webTeam
    */
    @RequiresPermissions("wuyou:web_team:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WebTeam webTeam) {
        return super.exportXls(request, webTeam, WebTeam.class, "web顾问团队标签");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:web_team:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WebTeam.class);
    }

}
