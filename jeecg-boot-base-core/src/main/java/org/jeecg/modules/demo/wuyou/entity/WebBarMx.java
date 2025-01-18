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
 * @Description: 网站内容标签
 * @Author: jeecg-boot
 * @Date:   2024-10-11
 * @Version: V1.0
 */
@Data
@TableName("web_bar_mx")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_bar_mx对象", description="网站内容标签")
public class WebBarMx implements Serializable {
    private static final long serialVersionUID = 1L;

	/**主键*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "主键")
    private String id;
	/**创建人*/
    //@ApiModelProperty(value = "创建人")
    private String createBy;
	/**创建日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    //@ApiModelProperty(value = "创建日期")
    private Date createTime;
	/**更新日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    //@ApiModelProperty(value = "更新日期")
    private Date updateTime;
	/**标题*/
	@Excel(name = "标题", width = 15)
    //@ApiModelProperty(value = "标题")
    private String title;
	/**关键词*/
	@Excel(name = "关键词", width = 15)
    //@ApiModelProperty(value = "关键词")
    private String keywords;
	/**描述*/
	@Excel(name = "描述", width = 15)
    //@ApiModelProperty(value = "描述")
    private String description;
	/**url*/
	@Excel(name = "url", width = 15)
    //@ApiModelProperty(value = "url")
    private String pageUrl;
	/**a1*/
	@Excel(name = "a1", width = 15)
    //@ApiModelProperty(value = "a1")
    private String a1;
	/**a2*/
	@Excel(name = "a2", width = 15)
    //@ApiModelProperty(value = "a2")
    private String a2;
	/**a3*/
	@Excel(name = "a3", width = 15)
    //@ApiModelProperty(value = "a3")
    private String a3;
	/**a4*/
	@Excel(name = "a4", width = 15)
    //@ApiModelProperty(value = "a4")
    private String a4;
	/**a5*/
	@Excel(name = "a5", width = 15)
    //@ApiModelProperty(value = "a5")
    private String a5;
}
