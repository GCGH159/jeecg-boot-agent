package org.jeecg.modules.demo.wuyou.api;

import java.util.*;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import org.jeecg.config.shiro.IgnoreAuth;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.demo.wuyou.entity.*;
import org.jeecg.modules.demo.wuyou.service.*;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecg.modules.demo.wuyou.vo.WebReadyVomx;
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

 * @Description: 文章内容
 * @Author: ONE
 * @Date:   2024-10-08
 * @Version: V1.0
 */
//@Tag="文章内容-APi服务")
@RestController
@RequestMapping("/api/wuyou/webReadymx")
@Slf4j
public class WebReadymxControllerApi extends JeecgController<WebReadymx, IWebReadymxService> {
	@Autowired
	private IWebReadymxService webReadymxService;

	@Autowired
	private IWebHotshoolService webHotshoolService;
	 @Autowired
	 private IWebHotshoolmxService webHotshoolmxService;
	@Autowired
	private IWebReadyService webReadyService;

	@Autowired
	private IWebTeammxService webTeammxService;

	/**
	 * 分页列表查询
	 *
	 * @param webReadymx
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "文章内容-分页列表查询")
	//@ApiOperation(value="文章内容-分页列表查询", notes="文章内容-分页列表查询")
	@GetMapping(value = "/list")
	@IgnoreAuth
	@AutoLog
	public Result<IPage<WebReadymx>> queryPageList(WebReadymx webReadymx,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<WebReadymx> queryWrapper = QueryGenerator.initQueryWrapper(webReadymx, req.getParameterMap());
		Page<WebReadymx> page = new Page<WebReadymx>(pageNo, pageSize);
		IPage<WebReadymx> pageList = webReadymxService.page(page,queryWrapper);

		return Result.OK(pageList);
	}

	/**
	 *   添加
	 *
	 * @param webReadymx
	 * @return
	 */
	@AutoLog(value = "文章内容-添加")
	//@ApiOperation(value="文章内容-添加", notes="文章内容-添加")
	@PostMapping(value = "/add")
	@IgnoreAuth
	public Result<String> add(@RequestBody WebReadymx webReadymx) {
		webReadymxService.save(webReadymx);
		return Result.OK("添加成功！");
	}

	/**
	 *  编辑
	 *
	 * @param webReadymx
	 * @return
	 */
	@AutoLog(value = "文章内容-编辑")
	//@ApiOperation(value="文章内容-编辑", notes="文章内容-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	@IgnoreAuth
	public Result<String> edit(@RequestBody WebReadymx webReadymx) {
		webReadymxService.updateById(webReadymx);

		return Result.OK("编辑成功!");

	}

	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "文章内容-通过id删除")
	//@ApiOperation(value="文章内容-通过id删除", notes="文章内容-通过id删除")
	@DeleteMapping(value = "/delete")
	@IgnoreAuth
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {

		webReadymxService.removeById(id);

		return Result.OK("删除成功!");
	}

	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "文章内容-批量删除")
	//@ApiOperation(value="文章内容-批量删除", notes="文章内容-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.webReadymxService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}

	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "文章内容-通过id查询")
	//@ApiOperation(value="文章内容-通过id查询", notes="文章内容-通过id查询")
	@GetMapping(value = "/queryById")
	@IgnoreAuth
	public Result<HashMap<String,Object>>queryById(@RequestParam(name="id",required=true) String id) {
		WebReadymx webReadymx = webReadymxService.getById(id);
		if(webReadymx==null) {
			return Result.error("未找到对应数据");
		}
		WebReady byId = webReadyService.getById(webReadymx.getReadyId());
//		WebHotshool byId1 = webHotshoolService.getById(webReadymx.getHotshoolId());
		WebTeammx byId1 = webTeammxService.getById(webReadymx.getTeammxId());

//		WebHotshoolmx byId2 = webHotshoolmxService.getById(webReadymx.getHotshoolmxId());

		WebReadymx prevArticle = webReadymxService.getOne(new LambdaQueryWrapper<WebReadymx>()
				.select(WebReadymx::getId,WebReadymx::getTitle,WebReadymx::getImgurl)
				.lt(WebReadymx::getNewsId, id)
				.orderByDesc(WebReadymx::getNewsId)
				.last("LIMIT 1"));

//		String prevArticleId = (prevArticle != null) ? prevArticle.getId() : "-1";

		// 获取下一篇文章的 ID
		WebReadymx nextArticle = webReadymxService.getOne(new LambdaQueryWrapper<WebReadymx>()
				.select(WebReadymx::getId,WebReadymx::getTitle,WebReadymx::getImgurl)
				.gt(WebReadymx::getNewsId, id)
				.orderByAsc(WebReadymx::getNewsId)
				.last("LIMIT 1"));

//		String nextArticleId = (nextArticle != null) ? nextArticle.getId() : "-1"
		HashMap<String,Object> map=new HashMap<>();
		map.put("webReadymx",webReadymx);
		map.put("prevArticle", prevArticle);
		map.put("nextArticle", nextArticle);
		map.put("WebReady",byId);
		if (byId1 != null){
			map.put("WebTeammx",byId1);
		}
//		if (byId2 != null){
//		map.put("WebHotshoolmx_images",byId2.getImageurl());
//		map.put("WebHotshoolmx_id",byId2.getIdOrderShool());
//		map.put("WebHotshoolmx_name",byId2.getSchoolname());
//			}

		return Result.OK(map);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param webReadymx
    */
    @RequiresPermissions("wuyou:web_readymx:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WebReadymx webReadymx) {
        return super.exportXls(request, webReadymx, WebReadymx.class, "文章内容");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wuyou:web_readymx:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WebReadymx.class);
    }

}
