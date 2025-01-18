package org.jeecg.modules.deepseek.pojo.Query;

import java.io.Serializable;
import java.util.Map;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.jeecg.modules.deepseek.pojo.BaseQuery;
import org.jeecg.modules.deepseek.pojo.SQLType;
import org.jeecgframework.poi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 顾问团队
 * @Author: jeecg-boot
 * @Date:   2025-01-12
 * @Version: V1.0
 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="顾问查询对象所需字段")
public class QueryWebTeammx extends BaseQuery implements Serializable {

	/**图片地址*/
    @Schema(description = "图片地址")
    private java.lang.String imageurl;
	/**团队人员名称*/
	@Excel(name = "团队人员名称", width = 15)
    @Schema(description = "团队人员名称")
    private java.lang.String teammxname;
	/**地区顾问*/
	@Excel(name = "地区顾问", width = 15)
    @Schema(description = "地区顾问")
    private java.lang.String areaadviser;
	/**负责地区*/
	@Excel(name = "负责地区", width = 15)
    @Schema(description = "负责地区")
    private java.lang.String importarea;
	/**咨询信息*/
	@Excel(name = "咨询信息", width = 15)
    @Schema(description = "咨询信息")
    private java.lang.String serviceinfo;
	/**排序名称*/
	@Excel(name = "排序名称", width = 15)
    @Schema(description = "排序名称")
    private java.lang.Integer seqId;
	/**案例总数*/
	@Excel(name = "案例总数", width = 15)
    @Schema(description = "案例总数")
    private java.lang.Integer casenumber;
	/**咨询认识*/
	@Excel(name = "咨询认识", width = 15)
    @Schema(description = "咨询认识")
    private java.lang.Integer personnumber;
	/**工作年限*/
	@Excel(name = "工作年限", width = 15)
    @Schema(description = "工作年限")
    private java.lang.Integer worktime;
	/**个人简介*/
	@Excel(name = "个人简介", width = 15)
    @Schema(description = "个人简介")
    private java.lang.String jiangjie;
	/**教育背景*/
	@Excel(name = "教育背景", width = 15)
    @Schema(description = "教育背景")
    private java.lang.String jaoyubeij;
	/**顾问级别*/
	@Excel(name = "顾问级别", width = 15)
    @Schema(description = "顾问级别")
    private java.lang.String dictionariesId;
}
