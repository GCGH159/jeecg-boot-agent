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

    // 构造函数 (可选，但推荐用于方便创建对象)
    public NoteData() {
    }

    public NoteData(String content, String sourceUrl, String copyTime, String remark) {
        this.content = content;
        this.sourceUrl = sourceUrl;
        this.copyTime = copyTime;
        this.remark = remark;
    }

    // Getter 和 Setter 方法
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public String getCopyTime() {
        return copyTime;
    }

    public void setCopyTime(String copyTime) {
        this.copyTime = copyTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "NoteData{" +
               "content='" + content + '\'' +
               ", sourceUrl='" + sourceUrl + '\'' +
               ", copyTime='" + copyTime + '\'' +
               ", remark='" + remark + '\'' +
               '}';
    }
}