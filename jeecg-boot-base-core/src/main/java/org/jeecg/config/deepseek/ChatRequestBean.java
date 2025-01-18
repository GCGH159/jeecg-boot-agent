package org.jeecg.config.deepseek;

import org.jeecg.modules.deepseek.pojo.ChatRequest;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.ai.openai.api.ResponseFormat;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Set;
@Component
public class ChatRequestBean {

    private Method method;
    private OpenAiChatModel deepseekChatModel;

    public ChatRequestBean(OpenAiChatModel deepseekChatModel) {
        this.deepseekChatModel = deepseekChatModel;
    }

//    public OpenAiApi.ChatCompletionRequest createChatRequest(String userMessage) throws Exception {
//        ChatRequest.Message system = new ChatRequest.Message("system", "你是公司内部的AI助手，请格式化输出内容到html的<body>标签中");
//        ChatRequest.Message user = new ChatRequest.Message("user", userMessage);
//
//        if (method == null) {
//            method = OpenAiChatModel.class.getDeclaredMethod("createRequest", Prompt.class, boolean.class);
//            method.setAccessible(true);
//        }
//
//        Prompt prompt = new Prompt(userMessage, OpenAiChatOptions.builder()
//                .responseFormat(ResponseFormat.builder()
//                        .type(ResponseFormat.Type.TEXT)
//                        .build())
//                .functions(Set.of("searchTeachersByName", "queryTeachersCount"))
//                .build());
//
//        return (OpenAiApi.ChatCompletionRequest) method.invoke(deepseekChatModel, prompt, false);
//    }


    public OpenAiApi.ChatCompletionRequest createChatRequestFunction() throws Exception {
//        ChatRequest.Message system = new ChatRequest.Message("system", "你是公司内部的AI助手，请格式化输出内容到html的<body>标签中");
        if (method == null) {
            method = OpenAiChatModel.class.getDeclaredMethod("createRequest", Prompt.class, boolean.class);
            method.setAccessible(true);
        }

        Prompt prompt = new Prompt("你是公司内部的AI助手，请格式化输出内容到html的<body>标签中", OpenAiChatOptions.builder()
                .responseFormat(ResponseFormat.builder()
                        .type(ResponseFormat.Type.TEXT)
                        .build())
//                .functions(Set.of("getManageableTableStructures", "getTableSchema"))
                .functions(Set.of("getWebjbinfoBySelected","getWebTeamMxBySelected","getWebSchoolMxBySelected"))
                .build());

        return (OpenAiApi.ChatCompletionRequest) method.invoke(deepseekChatModel, prompt, false);
    }


    public OpenAiApi.ChatCompletionRequest createChatRequestFunction1() throws Exception {
//        ChatRequest.Message system = new ChatRequest.Message("system", "你是公司内部的AI助手，请格式化输出内容到html的<body>标签中");
        if (method == null) {
            method = OpenAiChatModel.class.getDeclaredMethod("createRequest", Prompt.class, boolean.class);
            method.setAccessible(true);
        }

        Prompt prompt = new Prompt("你是公司内部的AI助手，请格式化输出内容到html的<body>标签中", OpenAiChatOptions.builder()
                .responseFormat(ResponseFormat.builder()
                        .type(ResponseFormat.Type.TEXT)
                        .build())
                .functions(Set.of("getManageableTableStructures", "getTableSchema"))
//                .functions(Set.of("getWebjbinfoBySelected","getTeachersBySelectedTeam"))
                .build());

        return (OpenAiApi.ChatCompletionRequest) method.invoke(deepseekChatModel, prompt, false);
    }
}
