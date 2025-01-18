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
 * @Description: 学校
 * @Author: jeecg-boot
 * @Date:   2024-10-09
 * @Version: V1.0
 */
@Data
@TableName("web_hotshoolmx")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_hotshoolmx对象", description="学校")
public class WebHotshoolmx implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "id")
    private String id;
	/**hotshoolId*/
	@Excel(name = "hotshoolId", width = 15)
    //@ApiModelProperty(value = "hotshoolId")
    private String hotshoolId;
	/**row_id*/
	@Excel(name = "row_id", width = 15)
    //@ApiModelProperty(value = "row_id")
    private String rowId;
	/**学校名称*/
	@Excel(name = "学校名称", width = 15)
    //@ApiModelProperty(value = "学校名称")
    private String schoolname;
	/**英文名称*/
	@Excel(name = "英文名称", width = 15)
    //@ApiModelProperty(value = "英文名称")
    private String engthschoolname;
	/**图片地址*/
	@Excel(name = "图片地址", width = 15)
    //@ApiModelProperty(value = "图片地址")
    private String imageurl;
	/**学校排名*/
	@Excel(name = "学校排名", width = 15)
    //@ApiModelProperty(value = "学校排名")
    private String schooltop;
	/**学校类型*/
	@Excel(name = "学校类型", width = 15)
    //@ApiModelProperty(value = "学校类型")
    private String schooltype;
	/**国际生比*/
	@Excel(name = "国际生比", width = 15)
    //@ApiModelProperty(value = "国际生比")
    private String schoolper;
	/**录取率*/
	@Excel(name = "录取率", width = 15)
    //@ApiModelProperty(value = "录取率")
    private String schoolin;
	/**毕业率*/
	@Excel(name = "毕业率", width = 15)
    //@ApiModelProperty(value = "毕业率")
    private String schoolout;
	/**学费*/
	@Excel(name = "学费", width = 15)
    //@ApiModelProperty(value = "学费")
    private String schoolprice;
	/**排序名称*/
	@Excel(name = "排序名称", width = 15)
    //@ApiModelProperty(value = "排序名称")
    private Integer seqId;
	/**学校简介*/
	@Excel(name = "学校简介", width = 15)
    //@ApiModelProperty(value = "学校简介")
    //@NoField(key = "explainText")
    private String explainText;
	/**申请人数*/
	@Excel(name = "申请人数", width = 15)
    //@ApiModelProperty(value = "申请人数")
    private String applaynumber;
	/**学校地址*/
	@Excel(name = "学校地址", width = 15)
    //@ApiModelProperty(value = "学校地址")
    private String schooladdress;
	/**学校官网*/
	@Excel(name = "学校官网", width = 15)
    //@ApiModelProperty(value = "学校官网")
    private String schoolguangwa;
	/**世界USNEWS排名*/
	@Excel(name = "世界USNEWS排名", width = 15)
    //@ApiModelProperty(value = "世界USNEWS排名")
    private Integer shijeusnews;
	/**世界(QS)排名*/
	@Excel(name = "世界(QS)排名", width = 15)
    //@ApiModelProperty(value = "世界(QS)排名")
    private Integer shijieqs;
	/**就业率*/
	@Excel(name = "就业率", width = 15)
    //@ApiModelProperty(value = "就业率")
    private String jiuyelv;
	/**毕业薪资*/
	@Excel(name = "毕业薪资", width = 15)
    //@ApiModelProperty(value = "毕业薪资")
    private String biyxinzi;
	/**学生总数量*/
	@Excel(name = "学生总数量", width = 15)
    //@ApiModelProperty(value = "学生总数量")
    private String xueszongsu;
	/**研究生数量*/
	@Excel(name = "研究生数量", width = 15)
    //@ApiModelProperty(value = "研究生数量")
    private String jiangjiuszongs;
	/**本科生数量*/
	@Excel(name = "本科生数量", width = 15)
    //@ApiModelProperty(value = "本科生数量")
    private String benkezongs;
	/**国际学生比例*/
	@Excel(name = "国际学生比例", width = 15)
    //@ApiModelProperty(value = "国际学生比例")
    private String guojixuesbl;
	/**男女比例*/
	@Excel(name = "男女比例", width = 15)
    //@ApiModelProperty(value = "男女比例")
    private String nannvbl;
	/**强势专业*/
	@Excel(name = "强势专业", width = 15)
    //@ApiModelProperty(value = "强势专业")
    private String qiangshizy;
	/**热门专业*/
	@Excel(name = "热门专业", width = 15)
    //@ApiModelProperty(value = "热门专业")
    private String remengzy;
	/**选择该校的理由*/
	@Excel(name = "选择该校的理由", width = 15)
    //@ApiModelProperty(value = "选择该校的理由")
    private String xuanzeyxly;
	/**地理位置*/
	@Excel(name = "地理位置", width = 15)
    //@ApiModelProperty(value = "地理位置")
    private String diliweizhi;
	/**学校历史*/
	@Excel(name = "学校历史", width = 15)
    //@ApiModelProperty(value = "学校历史")
    private String xuexiaols;
	/**校园环境*/
	@Excel(name = "校园环境", width = 15)
    //@ApiModelProperty(value = "校园环境")
    private String xuexiaohj;
	/**学校特色*/
	@Excel(name = "学校特色", width = 15)
    //@ApiModelProperty(value = "学校特色")
    private String xuexiaots;
	/**院系设置*/
	@Excel(name = "院系设置", width = 15)
    //@ApiModelProperty(value = "院系设置")
    private String yuanxishezhi;
	/**教学特色*/
	@Excel(name = "教学特色", width = 15)
    //@ApiModelProperty(value = "教学特色")
    private String jiaoyetes;
	/**招生办信息*/
	@Excel(name = "招生办信息", width = 15)
    //@ApiModelProperty(value = "招生办信息")
    private String zsbxx;
	/**idOrderShool*/
	@Excel(name = "idOrderShool", width = 15)
    //@ApiModelProperty(value = "idOrderShool")
    private Integer idOrderShool;
}
