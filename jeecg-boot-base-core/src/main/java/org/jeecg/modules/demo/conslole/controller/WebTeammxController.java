//package org.jeecg.modules.demo.conslole.controller;
//
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//import java.io.IOException;
//import java.io.UnsupportedEncodingException;
//import java.net.URLDecoder;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.jeecg.common.api.vo.Result;
//import org.jeecg.common.system.query.QueryGenerator;
//import org.jeecg.common.system.query.QueryRuleEnum;
//import org.jeecg.common.util.oConvertUtils;
//import org.jeecg.modules.demo.conslole.entity.WebTeammx;
//import org.jeecg.modules.demo.conslole.service.IWebTeammxService;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import lombok.extern.slf4j.Slf4j;
//
//import org.jeecgframework.poi.excel.ExcelImportUtil;
//import org.jeecgframework.poi.excel.def.NormalExcelConstants;
//import org.jeecgframework.poi.excel.entity.ExportParams;
//import org.jeecgframework.poi.excel.entity.ImportParams;
//import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
//import org.jeecg.common.system.base.controller.JeecgController;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//import org.springframework.web.multipart.MultipartHttpServletRequest;
//import org.springframework.web.servlet.ModelAndView;
//import com.alibaba.fastjson.JSON;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import org.jeecg.common.aspect.annotation.AutoLog;
//import org.apache.shiro.authz.annotation.RequiresPermissions;
//
// /**
// * @Description: 顾问团队
// * @Author: jeecg-boot
// * @Date:   2025-01-12
// * @Version: V1.0
// */
////@Tag="顾问团队")
//@RestController
//@RequestMapping("/conslole/webTeammx")
//@Slf4j
//public class WebTeammxController extends JeecgController<WebTeammx, IWebTeammxService> {
//	@Autowired
//	private IWebTeammxService webTeammxService;
//
//	/**
//	 * 分页列表查询
//	 *
//	 * @param webTeammx
//	 * @param pageNo
//	 * @param pageSize
//	 * @param req
//	 * @return
//	 */
//	//@AutoLog(value = "顾问团队-分页列表查询")
//	@Operation(summary="顾问团队-分页列表查询")
//	@GetMapping(value = "/list")
//	public Result<IPage<WebTeammx>> queryPageList(WebTeammx webTeammx,
//								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
//								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
//								   HttpServletRequest req) {
//        QueryWrapper<WebTeammx> queryWrapper = QueryGenerator.initQueryWrapper(webTeammx, req.getParameterMap());
//		Page<WebTeammx> page = new Page<WebTeammx>(pageNo, pageSize);
//		IPage<WebTeammx> pageList = webTeammxService.page(page, queryWrapper);
//		return Result.OK(pageList);
//	}
//
//	/**
//	 *   添加
//	 *
//	 * @param webTeammx
//	 * @return
//	 */
//	@AutoLog(value = "顾问团队-添加")
//	@Operation(summary="顾问团队-添加")
//	@RequiresPermissions("conslole:web_teammx:add")
//	@PostMapping(value = "/add")
//	public Result<String> add(@RequestBody WebTeammx webTeammx) {
//		webTeammxService.save(webTeammx);
//		return Result.OK("添加成功！");
//	}
//
//	/**
//	 *  编辑
//	 *
//	 * @param webTeammx
//	 * @return
//	 */
//	@AutoLog(value = "顾问团队-编辑")
//	@Operation(summary="顾问团队-编辑")
//	@RequiresPermissions("conslole:web_teammx:edit")
//	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
//	public Result<String> edit(@RequestBody WebTeammx webTeammx) {
//		webTeammxService.updateById(webTeammx);
//		return Result.OK("编辑成功!");
//	}
//
//	/**
//	 *   通过id删除
//	 *
//	 * @param id
//	 * @return
//	 */
//	@AutoLog(value = "顾问团队-通过id删除")
//	@Operation(summary="顾问团队-通过id删除")
//	@RequiresPermissions("conslole:web_teammx:delete")
//	@DeleteMapping(value = "/delete")
//	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
//		webTeammxService.removeById(id);
//		return Result.OK("删除成功!");
//	}
//
//	/**
//	 *  批量删除
//	 *
//	 * @param ids
//	 * @return
//	 */
//	@AutoLog(value = "顾问团队-批量删除")
//	@Operation(summary="顾问团队-批量删除")
//	@RequiresPermissions("conslole:web_teammx:deleteBatch")
//	@DeleteMapping(value = "/deleteBatch")
//	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
//		this.webTeammxService.removeByIds(Arrays.asList(ids.split(",")));
//		return Result.OK("批量删除成功!");
//	}
//
//	/**
//	 * 通过id查询
//	 *
//	 * @param id
//	 * @return
//	 */
//	//@AutoLog(value = "顾问团队-通过id查询")
//	@Operation(summary="顾问团队-通过id查询")
//	@GetMapping(value = "/queryById")
//	public Result<WebTeammx> queryById(@RequestParam(name="id",required=true) String id) {
//		WebTeammx webTeammx = webTeammxService.getById(id);
//		if(webTeammx==null) {
//			return Result.error("未找到对应数据");
//		}
//		return Result.OK(webTeammx);
//	}
//
//    /**
//    * 导出excel
//    *
//    * @param request
//    * @param webTeammx
//    */
//    @RequiresPermissions("conslole:web_teammx:exportXls")
//    @RequestMapping(value = "/exportXls")
//    public ModelAndView exportXls(HttpServletRequest request, WebTeammx webTeammx) {
//        return super.exportXls(request, webTeammx, WebTeammx.class, "顾问团队");
//    }
//
//    /**
//      * 通过excel导入数据
//    *
//    * @param request
//    * @param response
//    * @return
//    */
//    @RequiresPermissions("conslole:web_teammx:importExcel")
//    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
//    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
//        return super.importExcel(request, response, WebTeammx.class);
//    }
//
//}
