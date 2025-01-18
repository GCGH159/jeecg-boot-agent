package org.jeecg.modules.deepseek.pojo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

@Data
public class BaseQuery {
    @Schema(description = "查询字段, key为字段名, value为查询类型分别有EQ,LIKE,GT,LT,NO_LIKE")
    private Map<String, SQLType> queryFields;

    @Schema(description = "排序字段, key为字段名, value为排序类型分别有ASC,DESC")
    private Map<String, SQLType> orderFields;

    @Schema(description = "查询多少条")
    private Integer pageSize;

    @Schema(description = "查询第几页")
    private Integer pageNo;

}
