package org.jeecg.modules.deepseek.controller.steam;


import lombok.extern.slf4j.Slf4j;
import org.jeecg.config.deepseek.ChatRequestBean;
import org.jeecg.config.shiro.IgnoreAuth;
import org.jeecg.modules.deepseek.pojo.ChatRequest;
import org.jeecg.modules.deepseek.pojo.ChatRequestExample;
import org.jeecg.modules.deepseek.pojo.Note;
import org.jeecg.modules.deepseek.service.NoteService;
import org.springframework.ai.model.function.FunctionCallback;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/note/api")
public class NoteController {
    @Autowired
    private NoteService noteService;

    @Autowired
    ChatRequestBean chatRequestBean;

    // 保存笔记
    @PostMapping("/save")
    @IgnoreAuth
    public ResponseEntity<String> saveNote(@RequestBody Note note)  {
        ChatRequest.Message system = new ChatRequest.Message("system", "你是公司内部的AI助手，请格式化输出内容到html的<body>标签中");
        ChatRequest.Message user = new ChatRequest.Message("user", note.getContent());
        OpenAiApi.ChatCompletionRequest currentWeather = chatRequestBean.createChatRequestFunctionNote();
        Map<String, ToolCallback> functionCallbackRegister = chatRequestBean.ToosBeanFetcher();
        List<OpenAiApi.FunctionTool> tools = currentWeather.tools();
        List<ChatRequest.Message> messages = new ArrayList<>(List.of(system, user));
        ResponseEntity<OpenAiApi.ChatCompletion> chatCompletionChunkResponseEntity = ChatRequestExample.requestDeepSeekChat(tools, messages);
        OpenAiApi.ChatCompletion body = chatCompletionChunkResponseEntity.getBody();
        if (body == null) {
            return ResponseEntity.ofNullable("失败");
        }
        List<OpenAiApi.ChatCompletion.Choice> choices = body.choices();
        if (choices.isEmpty()) {
            return ResponseEntity.ofNullable("失败");
        }
        List<OpenAiApi.ChatCompletionMessage.ToolCall> toolCalls = body.choices().get(0).message().toolCalls();
        if (toolCalls == null || toolCalls.isEmpty()) {
            return ResponseEntity.ofNullable("失败");
        }
        body.choices().forEach(choice -> {

            List<OpenAiApi.ChatCompletionMessage.ToolCall> toolCalls1 = choice.message().toolCalls();

            //TODO 管理添加的功能，需要人工二次确认才可行
            Iterator<OpenAiApi.ChatCompletionMessage.ToolCall> iterator = toolCalls1.iterator();
            while (iterator.hasNext()) {
                OpenAiApi.ChatCompletionMessage.ToolCall toolCall = iterator.next(); // 获取当前元素
                FunctionCallback functionCallback = functionCallbackRegister.get(toolCall.function().name());
                String call = functionCallback.call(toolCall.function().arguments());
                log.info(call);
                // 如果不是最后一个元素，继续迭代
                if (iterator.hasNext()) {

                } else {
                    // 如果是最后一个元素，执行额外的逻辑
                    ResponseEntity<OpenAiApi.ChatCompletion>
                            chatCompletionChunkResponseEntity1 = ChatRequestExample.requestDeepSeekChat(null, List.of(
                            system,
                            user,
                            new ChatRequest.Message("user", call)
                    ));

                }
            }
        });
        return ResponseEntity.ok("Note saved successfully");
    }

    // 获取所有笔记
    @GetMapping("/notes")
    @IgnoreAuth
    public ResponseEntity<List<Note>> getAllNotes() {
        return ResponseEntity.ok(noteService.getAllNotes());
    }

    // 检索特定种类笔记
    @GetMapping("/search")
    @IgnoreAuth
    public ResponseEntity<List<Note>> searchNotes(@RequestParam String category) {
        return ResponseEntity.ok(noteService.searchNotes(category));
    }

    // 获取所有分类
    @GetMapping("/categories")
    @IgnoreAuth
    public ResponseEntity<List<String>> getCategories() {
        return ResponseEntity.ok(noteService.getAllCategories());
    }
}
