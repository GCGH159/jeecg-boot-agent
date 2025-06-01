package org.jeecg.modules.deepseek.controller.steam;


import cn.hutool.json.JSONUtil;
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
        ChatRequest.Message system = new ChatRequest.Message("system", "你是一个笔记助手,请把用户的笔记存到向量数据库中");
        String jsonStr = JSONUtil.toJsonStr(note);
        ChatRequest.Message user = new ChatRequest.Message("user", jsonStr);
        ResponseEntity<OpenAiApi.ChatCompletion>
                chatCompletionChunkResponseEntity1 =null;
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
        for (OpenAiApi.ChatCompletion.Choice choice : body.choices()) {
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

//                    chatCompletionChunkResponseEntity1 = ChatRequestExample.requestDeepSeekChat(null, List.of(
//                            system,
//                            user,
//                            new ChatRequest.Message("user", call)
//                    ));

                }
            }
        }
//        chatCompletionChunkResponseEntity1.getBody().choices().get(0).message().content()
        return ResponseEntity.ok("添加成功");
    }

    // 获取所有笔记
    @GetMapping("/notes")
    @IgnoreAuth
    public ResponseEntity<List<Note>> getAllNotes() {
        return ResponseEntity.ok(noteService.getAllNotes());
    }

    // 检索特定种类笔记
    @PostMapping("/search")
    @IgnoreAuth
    public ResponseEntity<String> searchNotes(@RequestBody Note category) {
        ChatRequest.Message system = new ChatRequest.Message("system", "你是一个笔记助手,请把用户的需要检索的内容从向量数据库中检索出来");
        String jsonStr = JSONUtil.toJsonStr(category);
        ChatRequest.Message user = new ChatRequest.Message("user", "用户检索的内容"+jsonStr);
        ResponseEntity<OpenAiApi.ChatCompletion>
                chatCompletionChunkResponseEntity1 =null;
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
        for (OpenAiApi.ChatCompletion.Choice choice : body.choices()) {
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
//                     如果是最后一个元素，执行额外的逻辑

                    chatCompletionChunkResponseEntity1 = ChatRequestExample.requestDeepSeekChat(null, List.of(
                            system,
                            user,
                            new ChatRequest.Message("user", call)
                    ));

                }
            }
        }

        return ResponseEntity.ok( chatCompletionChunkResponseEntity1.getBody().choices().get(0).message().content());
    }
    }



