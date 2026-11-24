package com.example.myblog.controller;

import com.example.myblog.model.BlogProfile;
import com.example.myblog.model.MeResponse;
import com.example.myblog.model.PersonalProfile;
import org.springframework.web.bind.annotation.*;
import com.example.myblog.model.MessageRequest;

import java.util.ArrayList;
import java.util.List;

@RestController
public class HelloController {
    @GetMapping("/me")
    public MeResponse me() {
        MeResponse meResponse = new MeResponse();
        meResponse.name = "Xia";
        meResponse.owner = "Xia";
        meResponse.hobby = "gameing";
        meResponse.email = "lochimari@Gmail.com";

        return meResponse;
    }

    @GetMapping("/about")
    public String about() {
        return "This is Xia. Built with Spring Boot.";
    }

    @GetMapping("/profile")
    public BlogProfile profile() {
        BlogProfile blogProfile = new BlogProfile();
        blogProfile.name = "MyBlog";
        blogProfile.owner = "Your Name";
        blogProfile.message = "Nice to meet you.";
        blogProfile.city = "ShenZhen";
        return blogProfile;
    }

    @GetMapping("/myprofile")
    public PersonalProfile myprofile() {
        PersonalProfile profile = new PersonalProfile();
        profile.blogName = "03Test";
        profile.owner = "Xia";
        profile.introduction = "I am studying CS";
        profile.interests = "Mid west emo";
        profile.vision = "0.1";
        return profile;
    }

    private final List<MessageRequest> messages = new ArrayList<>();
    private long nextId = 1;

    @PostMapping("/messages")
    public MessageRequest create(@RequestBody MessageRequest request) {
        request.id = nextId++;
        messages.add(request);
        return request;
    }

    @GetMapping("/messages/{id}")
    public MessageRequest getMessages(@PathVariable Long id) {
        for (MessageRequest m : messages) {
            if (id.equals(m.id)) {
                return m;
            }
        }
        return null;

    }


    /*@GetMapping("/messages")
    public MessageRequest getmessages() {
        return messages.get(1);
    }
     */

    /*@GetMapping("/messages")
    public List<MessageRequest> list() {
        return messages;

    }
    */

    @GetMapping("/messages")
    public List<MessageRequest> NewList(@RequestParam(required = false) String keyword) {
        if (keyword == null) {
            return messages;                 // 没带关键字：全部返回
        }
        List<MessageRequest> found = new ArrayList<>();
        for (MessageRequest m : messages) {
            if (m.content.contains(keyword)) {
                found.add(m);
            }
        }
        return found;
    }
}
