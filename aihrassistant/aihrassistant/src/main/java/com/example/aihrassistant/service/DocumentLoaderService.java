package com.example.aihrassistant.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentLoaderService {

    private final PdfService pdfService;
    private final ChunkService chunkService;
    private final VectorStore vectorStore;

    public DocumentLoaderService(PdfService pdfService,
                                 ChunkService chunkService,
                                 VectorStore vectorStore) {

        this.pdfService = pdfService;
        this.chunkService = chunkService;
        this.vectorStore = vectorStore;
    }

    public String loadDocuments() throws Exception {

        String text = pdfService.readPdf();

        List<Document> documents = chunkService.chunk(text);

        vectorStore.add(documents);

        return "Documents loaded successfully!";
    }
}