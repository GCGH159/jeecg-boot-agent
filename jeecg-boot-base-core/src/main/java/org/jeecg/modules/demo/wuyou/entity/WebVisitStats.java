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
 * @Description: web_visit_stats
 * @Author: jeecg-boot
 * @Date:   2024-10-11
 * @Version: V1.0
 */
@Data
@TableName("web_visit_stats")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
//@ApiModelvalue="web_visit_stats对象", description="web_visit_stats")
public class WebVisitStats implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    //@ApiModelProperty(value = "id")
    private String id;
	/**标题*/
	@Excel(name = "标题", width = 15)
    //@ApiModelProperty(value = "标题")
    private String title;
	/**url*/
	@Excel(name = "url", width = 15)
    //@ApiModelProperty(value = "url")
    private String url;
	/**ip*/
	@Excel(name = "ip", width = 15)
    //@ApiModelProperty(value = "ip")
    private String ip;
	/**visitTime*/
	@Excel(name = "visitTime", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    //@ApiModelProperty(value = "visitTime")
    private Date visitTime;
	/**类型*/
	@Excel(name = "类型", width = 15)
    //@ApiModelProperty(value = "类型")
    private String clientType;

    @Excel(name = "跳转", width = 15)
    //@ApiModelProperty(value = "跳转")
    private String referer;
}
