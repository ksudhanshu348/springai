package com.samsungsds.springai.controller;

import com.samsungsds.springai.model.Answer;
import com.samsungsds.springai.model.Question;
import com.samsungsds.springai.service.ChatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.logging.Logger;

@Controller
public class ChatController {

    private final Logger logger = Logger.getLogger(ChatController.class.getName());

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/ask")
    @ResponseBody
    @Operation(summary = "Run Free Prompt", description = "Executes user input exactly as is without separate formatting")
    public Answer askQuestion(@Parameter(description = "prompt to execute") @RequestBody Question question) {
        return chatService.getAnswer(question);
    }

}
