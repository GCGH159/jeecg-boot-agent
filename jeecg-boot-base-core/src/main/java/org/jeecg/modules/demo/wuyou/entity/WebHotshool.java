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
 * @Description: 学校地区
 * @Author: jeecg-boot
 * @Date:   2024-10-09
 * @Version: V1.0
 */
@Data
@TableName("web_hotshool")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_hotshool对象", description="学校地区")
public class WebHotshool implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "id")
    private String id;
	/**名称*/
	@Excel(name = "名称", width = 15)
    //@ApiModelProperty(value = "名称")
    private String name;
	/**row_id*/
	@Excel(name = "row_id", width = 15)
    //@ApiModelProperty(value = "row_id")
    private String rowId;
	/**排序名称*/
	@Excel(name = "排序名称", width = 15)
    //@ApiModelProperty(value = "排序名称")
    private Integer seqId;
	/**备注*/
	@Excel(name = "备注", width = 15)
    //@ApiModelProperty(value = "备注")
    private String bz;
	/**跳转地址*/
	@Excel(name = "跳转地址", width = 15)
    //@ApiModelProperty(value = "跳转地址")
    private String pushurl;
	/**英文地址*/
	@Excel(name = "英文地址", width = 15)
    //@ApiModelProperty(value = "英文地址")
    private String englishName;
}
