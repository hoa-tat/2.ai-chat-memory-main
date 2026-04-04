package com.javatechie.tool;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class OpenAIChatToolCallingService {
    /*private final ChatClient chatClient;

    private final RealTimeDataTool realTimeDataTool;

    private final ITSupportTicketTool itSupportTicketTool;

    public OpenAIChatToolCallingService(ChatClient chatClient,
                                        RealTimeDataTool realTimeDataTool, ITSupportTicketTool itSupportTicketTool) {
        this.chatClient = chatClient;
        this.realTimeDataTool = realTimeDataTool;
        this.itSupportTicketTool = itSupportTicketTool;
    }

    public String askToAI(String message) {
        return chatClient
                .prompt(message)
                .system("""
                        You are an IT support assistant. 
                        You can help users to create support tickets, add comments to existing tickets, 
                        escalate tickets to high priority, get details of a ticket by ID 
                        and list all support tickets.
                    """)
                .tools(realTimeDataTool, itSupportTicketTool)
                .call()
                .content();
    }*/
}
