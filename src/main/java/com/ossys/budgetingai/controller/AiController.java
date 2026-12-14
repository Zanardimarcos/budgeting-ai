package com.ossys.budgetingai.controller;

import com.ossys.budgetingai.dto.ChatRequest;
import com.ossys.budgetingai.dto.ChatResponse;
import com.ossys.budgetingai.service.AiService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiService service;

    public AiController(AiService service) {
        this.service = service;
    }

    @PostMapping("/chat")
    public ChatResponse conversar(
            @Valid @RequestBody ChatRequest request) {

        return new ChatResponse(
                service.conversar(request.message())
        );
    }
}