package org.jeecg.modules.demo.wuyou.api;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


import org.jeecg.config.shiro.IgnoreAuth;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.demo.wuyou.entity.WebOverseasMajors;
import org.jeecg.modules.demo.wuyou.entity.WebSchoolClass;
import org.jeecg.modules.demo.wuyou.service.IWebHotshoolmxService;
import org.jeecg.modules.demo.wuyou.service.IWebOverseasMajorsService;
import org.jeecg.modules.demo.wuyou.service.IWebSchoolClassService;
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

 * @Description: 海外院校—学院分类表
 * @Author: ONE
 * @Date:   2024-10-10
 * @Version: V1.0
 */
//@Tag="海外院校—学院分类表-APi服务")
@RestController
@RequestMapping("/api/wuyou/webSchoolClass")
@Slf4j
public class WebSchoolClassControllerApi extends JeecgController<WebSchoolClass, IWebSchoolClassService> {
	@Autowired
	private IWebSchoolClassService webSchoolClassService;

	@Autowired
	private IWebHotshoolmxService webHotshoolmxService;

	@Autowired
	private IWebOverseasMajorsService webOversasMajorsService;

	/**
	 * 分页列表查询
	 *
	 * @param webSchoolClass
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "海外院校—学院分类表-分页列表查询")
	//@ApiOperation(value="海外院校—学院分类表-分页列表查询", notes="海外院校—学院分类表-分页列表查询")
	@GetMapping(value = "/list")
	@IgnoreAuth
	public Result<IPage<WebSchoolClass>> queryPageList(WebSchoolClass webSchoolClass,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<WebSchoolClass> queryWrapper = QueryGenerator.initQueryWrapper(webSchoolClass, req.getParameterMap());
		Page<WebSchoolClass> page = new Page<WebSchoolClass>(pageNo, pageSize);
		IPage<WebSchoolClass> pageList = webSchoolClassService.page(page, queryWrapper);
		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param webSchoolClass
	 * @return
	 */
	@AutoLog(value = "海外院校—学院分类表-添加")
	//@ApiOperation(value="海外院校—学院分类表-添加", notes="海外院校—学院分类表-添加")
	@PostMapping(value = "/add")
	@IgnoreAuth
	public Result<String> add(@RequestBody WebSchoolClass webSchoolClass) {
		webSchoolClassService.save(webSchoolClass);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param webSchoolClass
	 * @return
	 */
	@AutoLog(value = "海外院校—学院分类表-编辑")
	//@ApiOperation(value="海外院校—学院分类表-编辑", notes="海外院校—学院分类表-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	@IgnoreAuth
	public Result<String> edit(@RequestBody WebSchoolClass webSchoolClass) {
		webSchoolClassService.updateById(webSchoolClass);

		return Result.OK("编辑成功!");

	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "海外院校—学院分类表-通过id删除")
	//@ApiOperation(value="海外院校—学院分类表-通过id删除", notes="海外院校—学院分类表-通过id删除")
	@DeleteMapping(value = "/delete")
	@IgnoreAuth
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		webSchoolClassService.removeById(id);

		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "海外院校—学院分类表-批量删除")
	//@ApiOperation(value="海外院校—学院分类表-批量删除", notes="海外院校—学院分类表-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.webSchoolClassService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "海外院校—学院分类表-通过id查询")
	//@ApiOperation(value="海外院校—学院分类表-通过id查询", notes="海外院校—学院分类表-通过id查询")
	@GetMapping(value = "/queryById")
	@IgnoreAuth
	public Map<String,Object> queryById(@RequestParam(name="id",required=true) String id) {
		WebSchoolClass webSchoolClass = webSchoolClassService.getById(id);
		HashMap<String, Object> data = new HashMap<String, Object>();

		if(webSchoolClass==null) {
			data.put("未找到对应数据","-1");
			return data;
		}
		data.put("webSchoolClass",webSchoolClass);
		data.put("SchoolMx", webHotshoolmxService.getById(webSchoolClass.getSchoolId()));
//		QueryWrapper<WebOverseasMajors> objectQueryWrapper = new QueryWrapper<>();
//		objectQueryWrapper.eq("school_id", webSchoolClass.getSchoolId()).eq("web_affiliated_college_id", webSchoolClass.getId());
//		Page<WebOverseasMajors> page = new Page<WebOverseasMajors>(0, 20);
//		data.put("SchoolCollegeMajors", webOversasMajorsService.page(page,objectQueryWrapper));
		return data;
	}

    /**
    * 导出excel
    *
    * @param request
    * @param webSchoolClass
    */
    @RequiresPermissions("wuyou:web_school_class:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WebSchoolClass webSchoolClass) {
        return super.exportXls(request, webSchoolClass, WebSchoolClass.class, "海外院校—学院分类表");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:web_school_class:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WebSchoolClass.class);
    }

}
