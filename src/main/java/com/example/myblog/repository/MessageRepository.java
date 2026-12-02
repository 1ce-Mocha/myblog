package com.example.myblog.repository;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;
import java.util.Optional;
import com.example.myblog.model.Message;

public interface MessageRepository {
    Message save(Message message);
    List<Message> findAll();
    Optional<Message> findById(Long id);
    // Week07 新增:关键词过滤 + 分页,全部在数据库侧完成
    Page<Message> search(String keyword, long page, long size);

}


