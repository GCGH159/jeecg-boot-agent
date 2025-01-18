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
 * @Description: 顾问团队
 * @Author: jeecg-boot
 * @Date:   2024-10-08
 * @Version: V1.0
 */
@Data
@TableName("web_teammx")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_teammx对象", description="顾问团队")
public class WebTeammx implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "id")
    private String id;
	/**row_id*/
	@Excel(name = "row_id", width = 15)
    //@ApiModelProperty(value = "row_id")
    private String rowId;
	/**teamId*/
	@Excel(name = "teamId", width = 15)
    //@ApiModelProperty(value = "teamId")
    private String teamId;
	/**图片地址*/
	@Excel(name = "图片地址", width = 15)
    //@ApiModelProperty(value = "图片地址")
    private String imageurl;
	/**团队人员名称*/
	@Excel(name = "团队人员名称", width = 15)
    //@ApiModelProperty(value = "团队人员名称")
    private String teammxname;
	/**地区顾问*/
	@Excel(name = "地区顾问", width = 15)
    //@ApiModelProperty(value = "地区顾问")
    private String areaadviser;
	/**负责地区*/
	@Excel(name = "负责地区", width = 15)
    //@ApiModelProperty(value = "负责地区")
    private String importarea;
	/**咨询信息*/
	@Excel(name = "咨询信息", width = 15)
    //@ApiModelProperty(value = "咨询信息")
    private String serviceinfo;

//    @Excel(name = "是否在职", width = 15)
//    //@ApiModelProperty(value = "是否在职")
//    private java.lang.Integer employmentStatus;
	/**排序名称*/
	@Excel(name = "排序名称", width = 15)
    //@ApiModelProperty(value = "排序名称")
    private Integer seqId;
	/**案例总数*/
	@Excel(name = "案例总数", width = 15)
    //@ApiModelProperty(value = "案例总数")
    private Integer casenumber;
	/**咨询认识*/
	@Excel(name = "咨询认识", width = 15)
    //@ApiModelProperty(value = "咨询认识")
    private Integer personnumber;
	/**工作年限*/
	@Excel(name = "工作年限", width = 15)
    //@ApiModelProperty(value = "工作年限")
    private Integer worktime;
	/**个人简介*/
	@Excel(name = "个人简介", width = 15)
    //@ApiModelProperty(value = "个人简介")
    private String jiangjie;
	/**教育背景*/
	@Excel(name = "教育背景", width = 15)
    //@ApiModelProperty(value = "教育背景")
    private String jaoyubeij;
	/**顾问级别*/
	@Excel(name = "顾问级别", width = 15)
    //@ApiModelProperty(value = "顾问级别")
    private String dictionariesId;
}
