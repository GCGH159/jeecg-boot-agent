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
 * @Description: banner图
 * @Author: jeecg-boot
 * @Date:   2024-10-08
 * @Version: V1.0
 */
@Data
@TableName("web_image_bar")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_image_bar对象", description="banner图")
public class WebImageBar implements Serializable {
    private static final long serialVersionUID = 1L;

	/**主键*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "主键")
    private String id;
	/**cdn地址*/
	@Excel(name = "cdn地址", width = 15)
    //@ApiModelProperty(value = "cdn地址")
    private String urlCdn;
	/**跳转地址*/
	@Excel(name = "跳转地址", width = 15)
    //@ApiModelProperty(value = "跳转地址")
    private String skipLink;
	/**图片*/
	@Excel(name = "图片", width = 15)
    //@ApiModelProperty(value = "图片")
    private String image;
	/**row_id*/
	@Excel(name = "row_id", width = 15)
    //@ApiModelProperty(value = "row_id")
    private String rowId;
}
