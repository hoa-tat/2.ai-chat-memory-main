package com.javatechie.config;

import com.javatechie.tool.ITSupportTicketTool;
import com.javatechie.tool.RealTimeDataTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Configuration
public class ChatClientToolCallingConfig {
    /*@Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {

        Advisor loggerAdvisor= new SimpleLoggerAdvisor();

        return chatClientBuilder
                .defaultAdvisors(List.of(loggerAdvisor))
                .build();
    }*/

    @Bean
    public List<ToolCallback> toolCallback(ITSupportTicketTool itSupportTicketTool,
                                           RealTimeDataTool realTimeDataTool) {
        return List.of(ToolCallbacks.from(itSupportTicketTool, realTimeDataTool));
    }

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder restTemplateBuilder) {
        return restTemplateBuilder.build();
    }
}
