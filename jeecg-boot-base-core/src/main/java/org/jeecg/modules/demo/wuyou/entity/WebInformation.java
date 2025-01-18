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
 * @Description: 网站信息
 * @Author: jeecg-boot
 * @Date:   2024-10-08
 * @Version: V1.0
 */
@Data
@TableName("web_information")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_information对象", description="网站信息")
public class WebInformation implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "id")
    private String id;
	/**网站名称*/
	@Excel(name = "网站名称", width = 15)
    //@ApiModelProperty(value = "网站名称")
    private String name;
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
	/**logo*/
	@Excel(name = "logo", width = 15)
    //@ApiModelProperty(value = "logo")
    private String logo;
	/**电话*/
	@Excel(name = "电话", width = 15)
    //@ApiModelProperty(value = "电话")
    private String tel;
	/**邮箱*/
	@Excel(name = "邮箱", width = 15)
    //@ApiModelProperty(value = "邮箱")
    private String email;
	/**QQ*/
	@Excel(name = "QQ", width = 15)
    //@ApiModelProperty(value = "QQ")
    private String qq;
	/**传真*/
	@Excel(name = "传真", width = 15)
    //@ApiModelProperty(value = "传真")
    private String fax;
	/**官网*/
	@Excel(name = "官网", width = 15)
    //@ApiModelProperty(value = "官网")
    private String weburl;
	/**地址*/
	@Excel(name = "地址", width = 15)
    //@ApiModelProperty(value = "地址")
    private String address;
	/**版权*/
	@Excel(name = "版权", width = 15)
    //@ApiModelProperty(value = "版权")
    private String copyright;
	/**技术支持*/
	@Excel(name = "技术支持", width = 15)
    //@ApiModelProperty(value = "技术支持")
    private String technology;
	/**备案*/
	@Excel(name = "备案", width = 15)
    //@ApiModelProperty(value = "备案")
    private String beian;
	/**aboutus1*/
	@Excel(name = "aboutus1", width = 15)
    //@ApiModelProperty(value = "aboutus1")
    private String aboutus1;
	/**aboutus2*/
	@Excel(name = "aboutus2", width = 15)
    //@ApiModelProperty(value = "aboutus2")
    private String aboutus2;
	/**new1*/
	@Excel(name = "new1", width = 15)
    //@ApiModelProperty(value = "new1")
    private String new1;
	/**new2*/
	@Excel(name = "new2", width = 15)
    //@ApiModelProperty(value = "new2")
    private String new2;
	/**咨询地址*/
	@Excel(name = "咨询地址", width = 15)
    //@ApiModelProperty(value = "咨询地址")
    private String zxurl;
	/**系统id*/
	@Excel(name = "系统id", width = 15)
    //@ApiModelProperty(value = "系统id")
    private String rowsId;
	/**备注*/
	@Excel(name = "备注", width = 15)
    //@ApiModelProperty(value = "备注")
    private String beizhu;
}
