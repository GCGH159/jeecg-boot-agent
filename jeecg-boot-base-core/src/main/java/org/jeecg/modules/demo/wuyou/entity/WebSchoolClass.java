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
 * @Description: 海外院校—学院分类表
 * @Author: jeecg-boot
 * @Date:   2024-10-10
 * @Version: V1.0
 */
@Data
@TableName("web_school_class")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_school_class对象", description="海外院校—学院分类表")
public class WebSchoolClass implements Serializable {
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
	/**海外院校*/
	@Excel(name = "海外院校", width = 15)
    //@ApiModelProperty(value = "海外院校")
    private String schoolId;
	/**海外学院分类*/
	@Excel(name = "海外学院分类", width = 15)
    //@ApiModelProperty(value = "海外学院分类")
    private String classifyId;
	/**院校类型*/
	@Excel(name = "院校类型", width = 15)
    //@ApiModelProperty(value = "院校类型")
    private String schoolClassId;
	/**海外院校_明文*/
	@Excel(name = "海外院校_明文", width = 15)
    //@ApiModelProperty(value = "海外院校_明文")
    private String schoolDext;
	/**海外学院分类_明文*/
	@Excel(name = "海外学院分类_明文", width = 15)
    //@ApiModelProperty(value = "海外学院分类_明文")
    private String classifyDext;
	/**院校类型_明文*/
	@Excel(name = "院校类型_明文", width = 15)
    //@ApiModelProperty(value = "院校类型_明文")
    private String schoolClassDext;
}
