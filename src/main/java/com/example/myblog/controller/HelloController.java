package com.example.myblog.controller;

import com.example.myblog.model.BlogProfile;
import com.example.myblog.model.MeResponse;
import com.example.myblog.model.PersonalProfile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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
        blogProfile.city="ShenZhen";
        return blogProfile;
    }
    @GetMapping("/myprofile")
    public PersonalProfile myprofile() {
        PersonalProfile profile = new PersonalProfile();
        profile.blogName = "03Test";
        profile.owner= "Xia";
        profile.introduction = "I am studying CS";
        profile.interests = "Mid west emo";
        profile.vision = "0.1";
        return profile;
    }

}
