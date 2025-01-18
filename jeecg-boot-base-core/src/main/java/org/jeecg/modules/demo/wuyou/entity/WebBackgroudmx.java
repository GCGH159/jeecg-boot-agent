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
 * @Description: 背景提升明细
 * @Author: jeecg-boot
 * @Date:   2024-10-08
 * @Version: V1.0
 */
@Data
@TableName("web_backgroudmx")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_backgroudmx对象", description="背景提升明细")
public class WebBackgroudmx implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "id")
    private String id;
	/**row_id*/
	@Excel(name = "row_id", width = 15)
    //@ApiModelProperty(value = "row_id")
    private String rowId;
	/**backgroudId*/
	@Excel(name = "backgroudId", width = 15)
    //@ApiModelProperty(value = "backgroudId")
    private String backgroudId;
	/**图片地址*/
	@Excel(name = "图片地址", width = 15)
    //@ApiModelProperty(value = "图片地址")
    private String imageurl;
	/**名称*/
	@Excel(name = "名称", width = 15)
    //@ApiModelProperty(value = "名称")
    private String name;
	/**标题*/
	@Excel(name = "标题", width = 15)
    //@ApiModelProperty(value = "标题")
    private String title;
	/**排序名称*/
	@Excel(name = "排序名称", width = 15)
    //@ApiModelProperty(value = "排序名称")
    private Integer seqId;
	/**价格*/
	@Excel(name = "价格", width = 15)
    //@ApiModelProperty(value = "价格")
    private String backgroudprice;
	/**适合人群*/
	@Excel(name = "适合人群", width = 15)
    //@ApiModelProperty(value = "适合人群")
    private String shiherenyuan;
	/**项目收获*/
	@Excel(name = "项目收获", width = 15)
    //@ApiModelProperty(value = "项目收获")
    private String projecthash;
	/**岗位方向和名称*/
	@Excel(name = "岗位方向和名称", width = 15)
    //@ApiModelProperty(value = "岗位方向和名称")
    private String gangwe;
	/**项目形式*/
	@Excel(name = "项目形式", width = 15)
    //@ApiModelProperty(value = "项目形式")
    private String projectway;
	/**适合专业*/
	@Excel(name = "适合专业", width = 15)
    //@ApiModelProperty(value = "适合专业")
    private String shehezhuangye;
	/**说明*/
	@Excel(name = "说明", width = 15)
    //@ApiModelProperty(value = "说明")
    //@NoField(key = "explainText")
    private String explainText;
	/**阅读量*/
	@Excel(name = "阅读量", width = 15)
    //@ApiModelProperty(value = "阅读量")
    private Integer readtimes;
	/**作者*/
	@Excel(name = "作者", width = 15)
    //@ApiModelProperty(value = "作者")
    private String zuozhe;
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
}
