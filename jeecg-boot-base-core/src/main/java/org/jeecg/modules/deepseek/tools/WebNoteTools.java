package org.jeecg.modules.deepseek.tools;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.modules.deepseek.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import java.util.function.Function;


@Slf4j
@Configuration
public class WebNoteTools {

    @Autowired
    private NoteService noteService;

    @Schema(description = "用户内容填充到这个方法里面，没有就为空")
    public record NoteTextParsingRequest(
            @Schema(description = "概述")
            String noteText,
            @Schema(description = "标题")
            String noteTitle,
            @Schema(description = "内容")
            String noteContent,
            @Schema(description = "表述位置")
            String notePosition,
            @Schema(description = "作者")
            String noteAuthor,
            @Schema(description = "日期")
            String noteDate,
            @Schema(description = "类型")
            String noteType,
            @Schema(description = "来源")
            String noteSource,
            @Schema(description = "链接")
            String noteSourceUrl,
            @Schema(description = "关键字")
            String noteKeyWord,
            @Schema(description = "心情")
            String noteMood
    ){
    }
    @Bean
    @Description("将信息存到向量数据库,根据用户内容填充到这个方法里面，无法填充的字段就为空")
    public Function<NoteTextParsingRequest, Boolean> getNoteTextParsing() {
        return (request) -> {
            noteService.saveNote(request);
            return true;
        };
    }


}
