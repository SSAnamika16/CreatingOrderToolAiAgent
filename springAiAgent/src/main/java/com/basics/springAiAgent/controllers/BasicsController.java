package com.basics.springAiAgent.controllers;


import com.basics.springAiAgent.tools.OrderTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicsController {


    private final ChatClient chatClient;
    private final OrderTools orderTools;

    public BasicsController(ChatClient.Builder chatClientBuilder,
                            OrderTools orderTools) {
        this.chatClient = chatClientBuilder.build();      //this giving instance of chatclient
        this.orderTools = orderTools;
    }

    @GetMapping("/api/chat")
    public String chat(@RequestParam String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/api/orders")
    public String orders(@RequestParam String message) {
        return chatClient.prompt()
                .system("You help customers with their orders. Only lookupOrderTools. Never Guess. Any unrelated Question")
                .user(message)
                .tools(orderTools)
                .call()
                .content();
    }



}


//{{baseUrl}}/api/orders?message=Where is my order 0-1001