package org.jeecg.modules.deepseek.config;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static dev.langchain4j.store.embedding.filter.MetadataFilterBuilder.metadataKey;

@Configuration
public class chat4jConfig {
    @Bean
    public EmbeddingModel getEmbeddingModel() {
        EmbeddingModel embeddingModel = OpenAiEmbeddingModel.builder()
                .baseUrl("https://api.siliconflow.cn/v1")
//                .proxy(new Proxy(Proxy.Type.HTTP,new InetSocketAddress("127.0.0.1", 7890)))
                .apiKey("sk-nrvjihoykgbjabnelziszukgkcankraqcwtvohvpcuepuyyz").modelName("Pro/BAAI/bge-m3").logRequests(true).logResponses(true).dimensions(1024)
                .build();
        return embeddingModel;
    }

    @Bean("InMemoryEmbeddingStore")
    public InMemoryEmbeddingStore<TextSegment>  embeddingStore(){
        return  new InMemoryEmbeddingStore<TextSegment>();
    }





}
