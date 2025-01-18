package org.jeecg.modules.deepseek.pojo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class MatchRequest {
    @Schema(description = "我的学校")
    private String mySchool;
    @Schema(description = "留学意向地区")
    private String targetRegion;
    @Schema(description = "GPA")
    private double gpa;
    @Schema(description = "目标专业")
    private String targetMajor;



}
