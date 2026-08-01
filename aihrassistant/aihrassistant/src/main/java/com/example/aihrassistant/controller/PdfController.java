package com.example.aihrassistant.controller;

import com.example.aihrassistant.service.ChunkService;
import com.example.aihrassistant.service.PdfService;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PdfController {

    private final PdfService pdfService;
    private final ChunkService chunkService;

    public PdfController(PdfService pdfService,
                         ChunkService chunkService) {

        this.pdfService = pdfService;
        this.chunkService = chunkService;
    }

    @GetMapping("/chunks")
    public List<String> chunks() throws Exception {

        String text = pdfService.readPdf();

        return chunkService.chunk(text)
                .stream()
                .map(Document::getText)
                .toList();
    }
}