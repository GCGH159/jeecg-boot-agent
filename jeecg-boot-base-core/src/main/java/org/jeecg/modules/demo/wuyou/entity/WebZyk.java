package org.jeecg.modules.demo.wuyou.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableLogic;
//@ApiModelProperty(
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
 * @Description: 专业内容
 * @Author: jeecg-boot
 * @Date:   2024-10-10
 * @Version: V1.0
 */
@Data
@TableName("web_zyk")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_zyk对象", description="专业内容")
public class WebZyk implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "id")
    private String id;
	/**row_id*/
	@Excel(name = "row_id", width = 15)
    //@ApiModelProperty(value = "row_id")
    private String rowId;
	/**院校id*/
	@Excel(name = "院校id", width = 15)
    //@ApiModelProperty(value = "院校id")
    private String hotshoolmxId;
	/**专业类型*/
	@Excel(name = "专业类型", width = 15)
    //@ApiModelProperty(value = "专业类型")
    private String zytype;
	/**专业中文名*/
	@Excel(name = "专业中文名", width = 15)
    //@ApiModelProperty(value = "专业中文名")
    private String zychnia;
	/**专业英文名*/
	@Excel(name = "专业英文名", width = 15)
    //@ApiModelProperty(value = "专业英文名")
    private String zyenglish;
	/**排序名称*/
	@Excel(name = "排序名称", width = 15)
    //@ApiModelProperty(value = "排序名称")
    private Integer seqId;
	/**专业说明*/
	@Excel(name = "专业说明", width = 15)
    //@ApiModelProperty(value = "专业说明")
    //@NoField(key = "explainText")
    private String explainText;
	/**idOrderShool*/
	@Excel(name = "idOrderShool", width = 15)
    //@ApiModelProperty(value = "idOrderShool")
    private Integer idOrderShool;
}
