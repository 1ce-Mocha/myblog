package com.example.myblog.controller;


import com.example.myblog.dto.PageResult;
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
    /**
     * GET /messages                        → 第 1 窗,每窗 5 条
     * GET /messages?keyword=hello          → 含 hello 的那一窗
     * GET /messages?keyword=hello&page=2&size=2 → 过滤 + 翻页
     * 返回 { items, total, page, size };没命中就是空,不是报错。
     */

    @GetMapping("/messages")
    public PageResult<Message> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") long page,
            @RequestParam(defaultValue = "5") long size) {
        return messageService.search(keyword, page, size);
    }

    @GetMapping("/messages/{id}")
    public Message getOne(@PathVariable Long id) {
        return messageService.findById(id).orElse(null);   // 保持原来的"查不到返回 null"
    }



}
