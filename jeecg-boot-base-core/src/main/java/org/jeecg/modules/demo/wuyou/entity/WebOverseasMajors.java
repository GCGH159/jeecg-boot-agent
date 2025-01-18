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
 * @Description: 海外专业
 * @Author: jeecg-boot
 * @Date:   2024-10-10
 * @Version: V1.0
 */
@Data
@TableName("web_overseas_majors")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_overseas_majors对象", description="海外专业")
public class WebOverseasMajors implements Serializable {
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
	/**更新人*/
    //@ApiModelProperty(value = "更新人")
    private String updateBy;
	/**更新日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    //@ApiModelProperty(value = "更新日期")
    private Date updateTime;
	/**所属部门*/
    //@ApiModelProperty(value = "所属部门")
    private String sysOrgCode;
	/**信息来源*/
	@Excel(name = "信息来源", width = 15)
    //@ApiModelProperty(value = "信息来源")
    private String laiyuan;
	/**学校id*/
	@Excel(name = "学校id", width = 15)
    //@ApiModelProperty(value = "学校id")
    private String schoolId;
	/**海外学院分类*/
	@Excel(name = "海外学院分类", width = 15)
    //@ApiModelProperty(value = "海外学院分类")
    private String webAffiliatedCollegeId;
	/**名称列表*/
	@Excel(name = "名称列表", width = 15)
    //@ApiModelProperty(value = "名称列表")
    private String zhuanyeName;
	/**专业链接*/
	@Excel(name = "专业链接", width = 15)
    //@ApiModelProperty(value = "专业链接")
    private String link;
	/**开学时间*/
	@Excel(name = "开学时间", width = 15)
    //@ApiModelProperty(value = "开学时间")
    private String kaixueTime;
	/**学位类型*/
	@Excel(name = "学位类型", width = 15)
    //@ApiModelProperty(value = "学位类型")
    private String degreeType;
	/**专业简介*/
	@Excel(name = "专业简介", width = 15)
    //@ApiModelProperty(value = "专业简介")
    private String jianli;
	/** 学费*/
	@Excel(name = " 学费", width = 15)
    //@ApiModelProperty(value = " 学费")
    private String xuefei;
	/**申请费*/
	@Excel(name = "申请费", width = 15)
    //@ApiModelProperty(value = "申请费")
    private String shenqingfei;
	/**雅思*/
	@Excel(name = "雅思", width = 15)
    //@ApiModelProperty(value = "雅思")
    private String ielts;
	/**托福*/
	@Excel(name = "托福", width = 15)
    //@ApiModelProperty(value = "托福")
    private String toefl;
	/**申请材料*/
	@Excel(name = "申请材料", width = 15)
    //@ApiModelProperty(value = "申请材料")
    private String materials;
    @Excel(name = "专业名称", width = 15)
    //@ApiModelProperty(value = "申请材料")
    private String majorName;

    @Excel(name = "专业id", width = 15)
    //@ApiModelProperty(value = "申请材料")
    private String majorNameId;
}
