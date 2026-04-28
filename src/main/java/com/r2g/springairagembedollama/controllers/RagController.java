package com.r2g.springairagembedollama.controllers;

import com.r2g.springairagembedollama.rags.ragService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RagController {
private ragService ragService;
public RagController(ragService ragService) {
this.ragService = ragService;
}

@PostMapping("/rag/ask")
    public String ask(@RequestBody String question){
    return ragService.ask(question);
}
}
