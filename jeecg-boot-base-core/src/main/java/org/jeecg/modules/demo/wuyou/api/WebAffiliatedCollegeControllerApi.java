package org.jeecg.modules.demo.wuyou.api;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.jeecg.common.aspect.annotation.PermissionData;
import org.jeecg.config.shiro.IgnoreAuth;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.demo.wuyou.entity.WebAffiliatedCollege;
import org.jeecg.modules.demo.wuyou.service.IWebAffiliatedCollegeService;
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

 * @Description: 所属学院
 * @Author: ONE
 * @Date:   2024-10-10
 * @Version: V1.0
 */
//@Tag="所属学院-APi服务")
@RestController
@RequestMapping("/api/wuyou/webAffiliatedCollege")
@Slf4j
public class WebAffiliatedCollegeControllerApi extends JeecgController<WebAffiliatedCollege, IWebAffiliatedCollegeService> {
	@Autowired
	private IWebAffiliatedCollegeService webAffiliatedCollegeService;

	/**
	 * 分页列表查询
	 *
	 * @param webAffiliatedCollege
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "所属学院-分页列表查询")
	//@ApiOperation(value="所属学院-分页列表查询", notes="所属学院-分页列表查询")
	@GetMapping(value = "/list")
	@IgnoreAuth
	public Result<IPage<WebAffiliatedCollege>> queryPageList(WebAffiliatedCollege webAffiliatedCollege,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		Map<String, String[]> parameterMap = req.getParameterMap();
		log.info("查询参数 = {}" , parameterMap);
		QueryWrapper<WebAffiliatedCollege> queryWrapper = QueryGenerator.initQueryWrapper(webAffiliatedCollege, req.getParameterMap());

		Page<WebAffiliatedCollege> page = new Page<WebAffiliatedCollege>(pageNo, pageSize);
		String s = queryWrapper.getCustomSqlSegment();
		log.info("queryWrapperSql = {}", s);
		IPage<WebAffiliatedCollege> pageList = webAffiliatedCollegeService.getFieldSelect(page, queryWrapper);

//		for (WebAffiliatedCollege item : pageList.getRecords() ){
//
//		}
//		System.out.println("pageList.getPages() = " + pageList.getPages());
//		System.out.println("pageList.toString() = " + pageList.toString());
		log.info("查询当前页:" + pageNo);
		log.info("查询当前大小:" + pageSize);
		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param webAffiliatedCollege
	 * @return
	 */
	@AutoLog(value = "所属学院-添加")
	//@ApiOperation(value="所属学院-添加", notes="所属学院-添加")
	@PostMapping(value = "/add")
	@IgnoreAuth
//	@LimitSubmit()
	public Result<String> add(@RequestBody WebAffiliatedCollege webAffiliatedCollege) {
		webAffiliatedCollegeService.save(webAffiliatedCollege);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param webAffiliatedCollege
	 * @return
	 */
	@AutoLog(value = "所属学院-编辑")
	//@ApiOperation(value="所属学院-编辑", notes="所属学院-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	@IgnoreAuth
	public Result<String> edit(@RequestBody WebAffiliatedCollege webAffiliatedCollege) {
		webAffiliatedCollegeService.updateById(webAffiliatedCollege);

		return Result.OK("编辑成功!");

	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "所属学院-通过id删除")
	//@ApiOperation(value="所属学院-通过id删除", notes="所属学院-通过id删除")
	@DeleteMapping(value = "/delete")
	@IgnoreAuth
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		webAffiliatedCollegeService.removeById(id);

		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "所属学院-批量删除")
	//@ApiOperation(value="所属学院-批量删除", notes="所属学院-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.webAffiliatedCollegeService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "所属学院-通过id查询")
	//@ApiOperation(value="所属学院-通过id查询", notes="所属学院-通过id查询")
	@GetMapping(value = "/queryById")
	@IgnoreAuth
	public Result<WebAffiliatedCollege> queryById(@RequestParam(name="id",required=true) String id) {
		WebAffiliatedCollege webAffiliatedCollege = webAffiliatedCollegeService.getById(id);
		if(webAffiliatedCollege==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(webAffiliatedCollege);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param webAffiliatedCollege
    */
    @RequiresPermissions("wuyou:web_affiliated_college:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WebAffiliatedCollege webAffiliatedCollege) {
        return super.exportXls(request, webAffiliatedCollege, WebAffiliatedCollege.class, "所属学院");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:web_affiliated_college:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WebAffiliatedCollege.class);
    }

}
