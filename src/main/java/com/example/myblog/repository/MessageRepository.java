package com.example.myblog.repository;

import java.util.List;
import java.util.Optional;
import com.example.myblog.model.Message;

public interface MessageRepository {
    Message save(Message message);
    List<Message> findAll();
    Optional<Message> findById(Long id);
}


