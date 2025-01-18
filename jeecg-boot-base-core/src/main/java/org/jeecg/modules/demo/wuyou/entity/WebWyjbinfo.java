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
 * @Description: offer展示
 * @Author: jeecg-boot
 * @Date:   2024-10-08
 * @Version: V1.0
 */
@Data
@TableName("web_wyjbinfo")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_wyjbinfo对象", description="offer展示")
public class WebWyjbinfo implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "id")
    private Integer id;
	/**row_id*/
	@Excel(name = "row_id", width = 15)
    //@ApiModelProperty(value = "row_id")
    private String rowId;
	/**名称*/
	@Excel(name = "名称", width = 15)
    //@ApiModelProperty(value = "名称")
    private String name;
	/**标题*/
	@Excel(name = "标题", width = 15)
    //@ApiModelProperty(value = "标题")
    private String castitle;
	/**时间*/
	@Excel(name = "时间", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    //@ApiModelProperty(value = "时间")
    private Date nametime;
	/**插入时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    //@ApiModelProperty(value = "插入时间")
    private Date createTime;
	/**学生姓名*/
	@Excel(name = "学生姓名", width = 15)
    //@ApiModelProperty(value = "学生姓名")
    private String casname;
	/**服务导师*/
	@Excel(name = "服务导师", width = 15)
    //@ApiModelProperty(value = "服务导师id")
    private String teachername;
	/**录取学校*/
	@Excel(name = "录取学校", width = 15)
    //@ApiModelProperty(value = "录取学校id")
    private String admissschool;
	/**录取专业*/
	@Excel(name = "录取专业", width = 15)
    //@ApiModelProperty(value = "录取专业")
    private String enrmajor;

    @Excel(name = "录取专业ID", width = 15)
    //@ApiModelProperty(value = "录取专业ID")
    private String enrmajorid;
	/**毕业学校*/
	@Excel(name = "毕业学校", width = 15)
    //@ApiModelProperty(value = "毕业学校")
    private String outschool;
	/**本科专业*/
	@Excel(name = "本科专业", width = 15)
    //@ApiModelProperty(value = "本科专业")
    private String schoolmajor;
	/**基本背景*/
	@Excel(name = "基本背景", width = 15)
    //@ApiModelProperty(value = "基本背景")
    private String casback;
	/**主要经历*/
	@Excel(name = "主要经历", width = 15)
    //@ApiModelProperty(value = "主要经历")
    private String mainexperience;
	/**Offer展示*/
	@Excel(name = "Offer展示", width = 15)
    //@ApiModelProperty(value = "Offer展示")
    private String imageurl;
	/**项目学费*/
	@Excel(name = "项目学费", width = 15)
    //@ApiModelProperty(value = "国家ID")
    private String projectprice;
	/**项目时长*/
	@Excel(name = "项目时长", width = 15)
    //@ApiModelProperty(value = "项目时长")
    private String projecttime;
	/**入学时间*/
	@Excel(name = "入学时间", width = 15)
    //@ApiModelProperty(value = "入学时间")
    private String shooltime;
	/**申请要求*/
	@Excel(name = "申请要求", width = 15)
    //@ApiModelProperty(value = "申请要求")
    private String applyask;
	/**语言要求*/
	@Excel(name = "语言要求", width = 15)
    //@ApiModelProperty(value = "语言要求")
    private String languageask;
	/**培养目标*/
	@Excel(name = "培养目标", width = 15)
    //@ApiModelProperty(value = "培养目标")
    private String targename;
	/**成功案例*/
	@Excel(name = "成功案例", width = 15)
    //@ApiModelProperty(value = "成功案例")
    private String successcase;
	/**申请成功率*/
	@Excel(name = "申请成功率", width = 15)
    //@ApiModelProperty(value = "申请成功率")
    private String applysuccess;
	/**失败案例*/
	@Excel(name = "失败案例", width = 15)
    //@ApiModelProperty(value = "失败案例")
    private String failcase;
	/**排序名称*/
	@Excel(name = "排序名称", width = 15)
    //@ApiModelProperty(value = "排序名称")
    private Integer seqId;
	/**更新日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    //@ApiModelProperty(value = "更新日期")
    private Date updateTime;
}
