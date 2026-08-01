package com.example.aihrassistant.controller;

import com.example.aihrassistant.service.DocumentLoaderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoadController {

    private final DocumentLoaderService loaderService;

    public LoadController(DocumentLoaderService loaderService) {
        this.loaderService = loaderService;
    }

    @GetMapping("/load")
    public String load() throws Exception {

        return loaderService.loadDocuments();
    }
}