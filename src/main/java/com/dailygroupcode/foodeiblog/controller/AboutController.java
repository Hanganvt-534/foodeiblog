package com.dailygroupcode.foodeiblog.controller;

import com.dailygroupcode.foodeiblog.model.About;
import com.dailygroupcode.foodeiblog.repository.AboutRepository;
import com.dailygroupcode.foodeiblog.service.imp.AboutService;
import org.springframework.web.bind.annotation.GetMapping;

public class AboutController {
    AboutService aboutService;
    @GetMapping
    About getAbout(){
        return AboutService.getAboutInfo();
    }
}
