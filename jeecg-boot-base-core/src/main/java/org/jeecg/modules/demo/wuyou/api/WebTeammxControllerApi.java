package org.jeecg.modules.demo.wuyou.api;

import java.util.*;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;

import org.jeecg.config.shiro.IgnoreAuth;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.demo.wuyou.entity.WebReadymx;
import org.jeecg.modules.demo.wuyou.entity.WebTeammx;
import org.jeecg.modules.demo.wuyou.entity.WebWyjbinfo;
import org.jeecg.modules.demo.wuyou.service.IWebReadymxService;
import org.jeecg.modules.demo.wuyou.service.IWebTeammxService;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecg.modules.demo.wuyou.service.IWebWyjbinfoService;
import org.jeecg.modules.demo.wuyou.vo.WebReadyVomx;
import org.jeecg.modules.demo.wuyou.vo.WebWyjbinfoVo;
import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import com.alibaba.fastjson.JSON;


import org.jeecg.common.aspect.annotation.AutoLog;
import org.apache.shiro.authz.annotation.RequiresPermissions;

 /**

 * @Description: 顾问团队
 * @Author: ONE
 * @Date:   2024-10-08
 * @Version: V1.0
 */
//@Tag="顾问团队-APi服务")
@RestController
@RequestMapping("/api/wuyou/webTeammx")
@Slf4j
public class WebTeammxControllerApi extends JeecgController<WebTeammx, IWebTeammxService> {
	@Autowired
	private IWebTeammxService webTeammxService;
	@Autowired
	private IWebReadymxService iwebReadymxService;


	@Autowired
	private IWebWyjbinfoService webWyjbinfoService;

	/**
	 * 分页列表查询
	 *
	 * @param webTeammx
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "顾问团队-分页列表查询")
	//@ApiOperation(value="顾问团队-分页列表查询", notes="顾问团队-分页列表查询")
	@GetMapping(value = "/list")
	@IgnoreAuth
	 @AutoLog
	public Result<IPage<WebTeammx>> queryPageList(WebTeammx webTeammx,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<WebTeammx> queryWrapper = QueryGenerator.initQueryWrapper(webTeammx, req.getParameterMap());
		Page<WebTeammx> page = new Page<WebTeammx>(pageNo, pageSize);
		IPage<WebTeammx> pageList = webTeammxService.page(page, queryWrapper);
		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param webTeammx
	 * @return
	 */
	@AutoLog(value = "顾问团队-添加")
	//@ApiOperation(value="顾问团队-添加", notes="顾问团队-添加")
	@PostMapping(value = "/add")
	@IgnoreAuth
	public Result<String> add(@RequestBody WebTeammx webTeammx) {
		webTeammxService.save(webTeammx);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param webTeammx
	 * @return
	 */
	@AutoLog(value = "顾问团队-编辑")
	//@ApiOperation(value="顾问团队-编辑", notes="顾问团队-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	@IgnoreAuth
	public Result<String> edit(@RequestBody WebTeammx webTeammx) {
		webTeammxService.updateById(webTeammx);

		return Result.OK("编辑成功!");

	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "顾问团队-通过id删除")
	//@ApiOperation(value="顾问团队-通过id删除", notes="顾问团队-通过id删除")
	@DeleteMapping(value = "/delete")
	@IgnoreAuth
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		webTeammxService.removeById(id);

		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "顾问团队-批量删除")
	//@ApiOperation(value="顾问团队-批量删除", notes="顾问团队-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.webTeammxService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "顾问团队-通过id查询")
	//@ApiOperation(value="顾问团队-通过id查询", notes="顾问团队-通过id查询")
	@GetMapping(value = "/queryById")
	@IgnoreAuth

	public Result<HashMap<String, Object>> queryById(@RequestParam(name="id",required=true) String id) {
		WebTeammx webTeammx = webTeammxService.getById(id);
		if(webTeammx==null) {
			return Result.error("未找到对应数据");
		}
//		List<WebReadymx> list = iwebReadymxService.list(new LambdaQueryWrapper<WebReadymx>().eq(WebReadymx::getTeammxId, id).last("LIMIT 20").select(true, ReflectionFieldUtil.getFieldFunctions(WebReadymx.class)));
		List<WebReadymx> list = iwebReadymxService.list(new QueryWrapper<WebReadymx>().eq("TEAMMX_ID", id).last("LIMIT 20").orderByDesc("create_time").select("ID","TITLE","CREATE_TIME"));

//		List<WebWyjbinfo> offer = webWyjbinfoService.list(new LambdaQueryWrapper<WebWyjbinfo>().eq(WebWyjbinfo::getTargename, id).last("LIMIT 20").select(true,ReflectionFieldUtil.getFieldFunctions(WebWyjbinfo.class)));
		List<WebWyjbinfo> offer = webWyjbinfoService.list(new QueryWrapper<WebWyjbinfo>().eq("targename", id).last("LIMIT 20").orderByDesc("NAMETIME").select("ID","NAME","NAMETIME"));

		HashMap<String, Object> map=new HashMap<>();
		map.put("webReadymxs",list);
		map.put("webTeammx",webTeammx);
		map.put("offer",offer);
		return Result.OK(map);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param webTeammx
    */
    @RequiresPermissions("wuyou:web_teammx:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WebTeammx webTeammx) {
        return super.exportXls(request, webTeammx, WebTeammx.class, "顾问团队");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:web_teammx:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WebTeammx.class);
    }

}
