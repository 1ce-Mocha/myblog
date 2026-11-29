package com.example.myblog.service;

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

    public List<Message> list(String keyword) {
        List<Message> all = repository.findAll();
        if (keyword == null) {
            return all;                 // 没带关键字：全部返回
        }
        List<Message> found = new ArrayList<>();
        for (Message m : all) {
            if (m.content.contains(keyword)) {
                found.add(m);
            }
        }
        return found;
    }
    public Optional<Message> findById(Long id) {
        // 委托给 repository
        return repository.findById(id);
    }

}


