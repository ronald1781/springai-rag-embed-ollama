package com.r2g.springairagembedollama.controllers;

import com.r2g.springairagembedollama.services.DocumentIndexService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
public class indexController {
    private final DocumentIndexService documentIndexService;

    public indexController(DocumentIndexService documentIndexService) {
        this.documentIndexService = documentIndexService;
    }

    @PostMapping("/index-upload/pdf")
    public Map<String, String> uploadPdf(@RequestParam("file") MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return Map.of("message", "file is empty");
        }
        if (file.getContentType() == null || !file.getContentType().startsWith("application/pdf")) {
            return Map.of("message", "file is not a PDF file");
        }
        try {
            documentIndexService.indexDocument(file);
            return Map.of("message", "Document indexed correctly");
        } catch (Exception e) {
            return Map.of("message", "Error al indexar el documento:".concat(e.getMessage()));
        }
    }
}
