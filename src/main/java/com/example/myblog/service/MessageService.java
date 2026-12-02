package com.example.myblog.service;

import com.example.myblog.dto.PageResult;
import com.example.myblog.model.Message;
import com.example.myblog.model.MessageRequest;
import com.example.myblog.repository.MessageRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

import java.util.ArrayList;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository repository;


    public MessageService(MessageRepository repository) {
        this.repository = repository;     // ← 谁调用构造器，谁负责传进来
    }


    public Message create(@RequestBody MessageRequest request) {
        Message m = new Message();
        m.content = request.content;
        return repository.save(m);

    }

    /**
     * 搜索 + 分页:keyword 为空就是纯翻页,有值就是"过滤后再翻页"。
     * 过滤、切片、计数都在 MySQL 里,不再全查回来用 Java 筛。
     */
    public PageResult<Message> search(String keyword, long page, long size) {
        var p = repository.search(keyword, page, size);
        return new PageResult<>(p.getRecords(), p.getTotal(),
                p.getCurrent(), p.getSize());
    }

    public Optional<Message> findById(Long id) {
        // 委托给 repository
        return repository.findById(id);
    }

}


