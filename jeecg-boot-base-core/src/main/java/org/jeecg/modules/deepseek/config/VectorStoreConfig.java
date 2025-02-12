//package org.jeecg.modules.deepseek.config;
//
//import org.springframework.ai.embedding.EmbeddingModel;
//import org.springframework.ai.openai.OpenAiEmbeddingModel;
//import org.springframework.ai.openai.api.OpenAiApi;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class VectorStoreConfig {
//
//    @Bean
//    public VectorStore vectorStore(JedisPooled jedisPooled, EmbeddingModel embeddingModel) {
//        return RedisVectorStore.builder(jedisPooled, embeddingModel)
//            .indexName("custom-index")
//            .prefix("custom-prefix")
//            .initializeSchema(true)
//            .build();
//    }
//
//    @Bean
//    public EmbeddingModel embeddingModel() {
//        return new OpenAiEmbeddingModel(new OpenAiApi("https://api.deepseek.com/v1/chat/completions",System.getenv("OPENAI_API_KEY")));
//    }
//
//    @Bean
//    public JedisPooled jedisPooled() {
//        return new JedisPooled("localhost", 6379); // 根据实际 Redis 配置
//    }
//}
