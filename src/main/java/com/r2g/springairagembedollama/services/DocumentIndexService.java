package com.r2g.springairagembedollama.services;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface DocumentIndexService {
    void indexDocument(MultipartFile file) throws IOException;
}
