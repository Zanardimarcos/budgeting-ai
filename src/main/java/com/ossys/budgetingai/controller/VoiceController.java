package com.ossys.budgetingai.controller;

import com.ossys.budgetingai.dto.VoiceResponse;
import com.ossys.budgetingai.service.AiService;
import com.ossys.budgetingai.service.AudioService;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;

@RestController
@RequestMapping("/api/voice")
public class VoiceController {

    private final AudioService audioService;
    private final AiService aiService;

    public VoiceController(
            AudioService audioService,
            AiService aiService) {

        this.audioService = audioService;
        this.aiService = aiService;
    }

    @PostMapping(
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public VoiceResponse conversar(
            @RequestParam("audio") MultipartFile audio)
            throws IOException {

        if (audio.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Arquivo de audio vazio"
            );
        }

        String transcription =
                audioService.transcrever(audio);

        String response =
                aiService.conversar(transcription);

        return new VoiceResponse(
                transcription,
                response
        );
    }
}