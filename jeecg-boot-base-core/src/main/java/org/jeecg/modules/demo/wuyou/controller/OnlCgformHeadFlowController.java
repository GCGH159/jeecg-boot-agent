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
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.demo.wuyou.entity.OnlCgformHeadFlow;
import org.jeecg.modules.demo.wuyou.service.IOnlCgformHeadFlowService;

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
 * @Description: onl_cgform_head_flow
 * @Author: jeecg-boot
 * @Date:   2024-11-14
 * @Version: V1.0
 */
//@Tag="onl_cgform_head_flow")
@RestController
@RequestMapping("/wuyou/onlCgformHeadFlow")
@Slf4j
public class OnlCgformHeadFlowController extends JeecgController<OnlCgformHeadFlow, IOnlCgformHeadFlowService> {
	@Autowired
	private IOnlCgformHeadFlowService onlCgformHeadFlowService;

	/**
	 * 分页列表查询
	 *
	 * @param onlCgformHeadFlow
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "onl_cgform_head_flow-分页列表查询")
	//@ApiOperation(value="onl_cgform_head_flow-分页列表查询", notes="onl_cgform_head_flow-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<OnlCgformHeadFlow>> queryPageList(OnlCgformHeadFlow onlCgformHeadFlow,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<OnlCgformHeadFlow> queryWrapper = QueryGenerator.initQueryWrapper(onlCgformHeadFlow, req.getParameterMap());
		Page<OnlCgformHeadFlow> page = new Page<OnlCgformHeadFlow>(pageNo, pageSize);
		IPage<OnlCgformHeadFlow> pageList = onlCgformHeadFlowService.page(page, queryWrapper);
		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param onlCgformHeadFlow
	 * @return
	 */
	@AutoLog(value = "onl_cgform_head_flow-添加")
	//@ApiOperation(value="onl_cgform_head_flow-添加", notes="onl_cgform_head_flow-添加")
	@RequiresPermissions("wuyou:onl_cgform_head:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody OnlCgformHeadFlow onlCgformHeadFlow) {
		onlCgformHeadFlowService.save(onlCgformHeadFlow);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param onlCgformHeadFlow
	 * @return
	 */
	@AutoLog(value = "onl_cgform_head_flow-编辑")
	//@ApiOperation(value="onl_cgform_head_flow-编辑", notes="onl_cgform_head_flow-编辑")
	@RequiresPermissions("wuyou:onl_cgform_head:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody OnlCgformHeadFlow onlCgformHeadFlow) {
		onlCgformHeadFlowService.updateById(onlCgformHeadFlow);
		return Result.OK("编辑成功!");
	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "onl_cgform_head_flow-通过id删除")
	//@ApiOperation(value="onl_cgform_head_flow-通过id删除", notes="onl_cgform_head_flow-通过id删除")
	@RequiresPermissions("wuyou:onl_cgform_head:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		onlCgformHeadFlowService.removeById(id);
		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "onl_cgform_head_flow-批量删除")
	//@ApiOperation(value="onl_cgform_head_flow-批量删除", notes="onl_cgform_head_flow-批量删除")
	@RequiresPermissions("wuyou:onl_cgform_head:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.onlCgformHeadFlowService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "onl_cgform_head_flow-通过id查询")
	//@ApiOperation(value="onl_cgform_head_flow-通过id查询", notes="onl_cgform_head_flow-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<OnlCgformHeadFlow> queryById(@RequestParam(name="id",required=true) String id) {
		OnlCgformHeadFlow onlCgformHeadFlow = onlCgformHeadFlowService.getById(id);
		if(onlCgformHeadFlow==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(onlCgformHeadFlow);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param onlCgformHeadFlow
    */
    @RequiresPermissions("wuyou:onl_cgform_head:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, OnlCgformHeadFlow onlCgformHeadFlow) {
        return super.exportXls(request, onlCgformHeadFlow, OnlCgformHeadFlow.class, "onl_cgform_head_flow");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:onl_cgform_head:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, OnlCgformHeadFlow.class);
    }

}
