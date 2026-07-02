package com.pranjal.AISupportService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.pranjal.AISupportService.service.AIService;

@RestController
public class AISupportController {

    @Autowired
    AIService aiSupportService;

    @GetMapping("/aisupport/{message}")
    public String aisupport(@PathVariable String message) {
        return aiSupportService.AIsupport(message);
    }
}