package com.hunkyhsu.springdemo.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {
    // client request to /app/chat
    @MessageMapping("/chat")
    // server broadcast to /topic/messages
    @SendTo("/topic/messages")
    public String processMessage(String message){
        return "Server: " + message;
    }
}
