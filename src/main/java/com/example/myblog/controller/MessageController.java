package com.example.myblog.controller;


import com.example.myblog.service.MessageService;
import com.example.myblog.model.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping("/messages")
    public Message create(@RequestBody MessageRequest request) {
        return messageService.create(request);
    }

    @GetMapping("/messages")
    public List<Message> list(@RequestParam(required = false) String keyword) {
        return messageService.list(keyword);
    }
    @GetMapping("/messages/{id}")
    public Message getOne(@PathVariable Long id) {
        return messageService.findById(id).orElse(null);   // 保持原来的"查不到返回 null"
    }



}
