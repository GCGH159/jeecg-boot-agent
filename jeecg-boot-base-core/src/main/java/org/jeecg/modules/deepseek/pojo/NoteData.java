// src/main/java/com/example/note/api/model/NoteData.java
package org.jeecg.modules.deepseek.pojo;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class NoteData {


    private String content;

    private String pageTitle;

    private String sourceUrl;

    private String copyTime;

    private String remark;

}