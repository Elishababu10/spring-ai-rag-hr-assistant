package com.example.aihrassistant.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
public class PdfService {

    public String readPdf() throws IOException {

        File file = new ClassPathResource("docs/hr_policy.pdf").getFile();

        PDDocument document = Loader.loadPDF(file);

        String text = new org.apache.pdfbox.text.PDFTextStripper().getText(document);

        document.close();

        return text;
    }
}