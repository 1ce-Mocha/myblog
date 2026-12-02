package com.example.myblog.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.myblog.mapper.MessageMapper;
import com.example.myblog.model.Message;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DbMessageRepository implements MessageRepository {

    private final MessageMapper messageMapper;

    public DbMessageRepository(MessageMapper messageMapper) {
        this.messageMapper = messageMapper;
    }

    @Override
    public Message save(Message message) {
        messageMapper.insert(message);                      // id 由 MySQL 生成并回填到 message.id
        return messageMapper.selectById(message.id);   // 再查回来：createdAt 才是库里那个值
    }

    @Override
    public List<Message> findAll() {
        return messageMapper.selectList(null);              // null = 无过滤条件，查全部
    }

    @Override
    public Optional<Message> findById(Long id) {
        return Optional.ofNullable(messageMapper.selectById(id));
    }

    @Override
    public Page<Message> search(String keyword, long page, long size) {
        LambdaQueryWrapper<Message> qw = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isBlank()) {
            qw.like(Message::getContent, keyword);  // WHERE content LIKE ?
        }
        qw.orderByDesc(Message::getCreatedAt)       // 新的在前,窗口才稳定
                .orderByDesc(Message::getId);             // 同一秒写入用 id 兜底
        return messageMapper.selectPage(new Page<>(page, size), qw);
    }

}