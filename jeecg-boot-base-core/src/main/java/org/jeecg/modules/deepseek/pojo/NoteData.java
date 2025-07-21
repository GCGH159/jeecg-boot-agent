// src/main/java/com/example/note/api/model/NoteData.java
package org.jeecg.modules.deepseek.pojo;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class NoteData {

    @Schema(description = "复制内容")
    private String content;
    @Schema(description = "页面标题")
    private String pageTitle;
    @Schema(description = "页面URL")
    private String sourceUrl;
    @Schema(description = "复制时间")
    private String copyTime;
    @Schema(description = "备注时间")
    private String remark;
    @Schema(description = "分类")
    private String classification;

}