package org.jeecg.modules.demo.wuyou.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableLogic;

import org.jeecg.common.constant.ProvinceCityArea;
import org.jeecg.common.util.SpringContextUtils;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecg.common.aspect.annotation.Dict;

import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 文章内容
 * @Author: jeecg-boot
 * @Date:   2024-10-08
 * @Version: V1.0
 */
@Data
@TableName("web_readymx")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_readymx对象", description="文章内容")
public class WebReadymx implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "id")
    private String id;



	/**web_ready中id*/
	@Excel(name = "web_ready中id", width = 15)
    //@ApiModelProperty(value = "web_ready中id")
    private String readyId;
	/**图片地址*/
	@Excel(name = "图片地址", width = 15)
    //@ApiModelProperty(value = "图片地址")
    private String imgurl;
	/**期数*/
	@Excel(name = "期数", width = 15)
    //@ApiModelProperty(value = "期数")
    private String periods;
	/**说明*/
	@Excel(name = "说明", width = 15)
    //@ApiModelProperty(value = "说明")
    private String explainInfo;
	/**row_id*/
	@Excel(name = "row_id", width = 15)
    //@ApiModelProperty(value = "row_id")
    private String rowId;
	/**文章id*/
	@Excel(name = "文章id", width = 15)
    //@ApiModelProperty(value = "文章id")
    private Integer newsId;
	/**排序名称*/
	@Excel(name = "排序名称", width = 15)
    //@ApiModelProperty(value = "排序名称")
    private Integer seqId;
	/**创建日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    //@ApiModelProperty(value = "创建日期")
    private Date createTime;
	/**标题*/
	@Excel(name = "标题", width = 15)
    //@ApiModelProperty(value = "标题")
    private String title;
	/**阅读量*/
	@Excel(name = "阅读量", width = 15)
    //@ApiModelProperty(value = "阅读量")
    private Integer readtimes;
	/**来源*/
	@Excel(name = "来源", width = 15)
    //@ApiModelProperty(value = "来源")
    private String sourceinfo;
	/**说明*/
	@Excel(name = "说明", width = 15)
    //@ApiModelProperty(value = "说明")
    //@NoField(key = "explainText")
    private String explainText;
	/**院校id*/
	@Excel(name = "院校id", width = 15)
    //@ApiModelProperty(value = "院校id")
    private String hotshoolmxId;
	/**keywords*/
	@Excel(name = "keywords", width = 15)
    //@ApiModelProperty(value = "keywords")
    private String keywords;
	/**description*/
	@Excel(name = "description", width = 15)
    //@ApiModelProperty(value = "description")
    private String description;
	/**国家id*/
	@Excel(name = "国家id", width = 15)
    //@ApiModelProperty(value = "国家id")
    private String hotshoolId;
	/**教师id*/
	@Excel(name = "教师id", width = 15)
    //@ApiModelProperty(value = "教师id")
    private String teammxId;
}
