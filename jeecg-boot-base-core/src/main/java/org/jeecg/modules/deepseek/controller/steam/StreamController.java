package org.jeecg.modules.deepseek.controller.steam;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jeecg.config.shiro.IgnoreAuth;
import org.jeecg.modules.deepseek.pojo.ChatRequest;
import org.jeecg.modules.deepseek.pojo.ChatRequestExample;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/deepseek/steam")
public class StreamController {



    @PostMapping(value = "/stream-proxy" ,produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    @IgnoreAuth
    public Flux<String> streamProxy(@RequestBody Map<String, Object> requestBody) {
        String targetUrl = "https://api.deepseek.com/chat/completions";
        String token = "Bearer sk-ec1956b29ea14537ac7b609056752ef9"; // 替换为你的 Token
        ChatRequest chatRequest = new ChatRequest();
        ChatRequest.Message system = new ChatRequest.Message("system", "你是公司内部的AI助手，请格式化输出内容到html的<body>标签中");
        ChatRequest.Message user = new ChatRequest.Message("user", "请将一个笑话");
        chatRequest.setMessages(List.of(system, user));
        ChatRequestExample chatRequestExample = new ChatRequestExample();
        try {
            return chatRequestExample.ChatDeepSeekSteam(chatRequest);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }



//    @GetMapping("/add")
//    public String addDocuments() {
//        List<Document> documents = List.of(
//                new Document("Spring AI rocks!! Spring AI rocks!! Spring AI rocks!! Spring AI rocks!! Spring AI rocks!!", Map.of("meta1", "meta1")),
//                new Document("The World is Big and Salvation Lurks Around the Corner"),
//                new Document("You walk forward facing the past and you turn back toward the future.", Map.of("meta2", "meta2")));
//
//// 将文档列表添加到 Redis 中
//// 文档内容会通过嵌入模型生成向量，并存储到 Redis 向量存储中
//        vectorStore.add(documents);
//
//// 检索与查询内容 "Spring" 最相似的文档
//// 1. 查询内容通过嵌入模型转换为向量
//// 2. 在 Redis 中寻找与查询向量最相似的向量
//// 3. 返回与这些向量对应的文档
//        List<Document> results = this.vectorStore.similaritySearch(
//                SearchRequest.builder().query("Spring").topK(5).build());
//        return "Documents added successfully";
//    }
}
