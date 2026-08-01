package com.example.aihrassistant.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChunkService {

    public List<Document> chunk(String text) {

        TokenTextSplitter splitter = new TokenTextSplitter();

        List<Document> documents = splitter.apply(List.of(new Document(text)));

        return documents;
    }
}