package com.ossys.budgetingai.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class AudioService {

    private final RestClient restClient;

    @Value("${groq.api.key}")
    private String apiKey;

    @Value("${groq.audio.url}")
    private String audioUrl;

    @Value("${groq.audio.model}")
    private String model;

    public AudioService() {
        this.restClient = RestClient.create();
    }

    public String transcrever(MultipartFile audio)
            throws IOException {

        ByteArrayResource resource =
                new ByteArrayResource(audio.getBytes()) {

                    @Override
                    public String getFilename() {
                        return audio.getOriginalFilename();
                    }
                };

        MultiValueMap<String, Object> body =
                new LinkedMultiValueMap<>();

        body.add("file", resource);
        body.add("model", model);
        body.add("language", "pt");
        body.add("response_format", "json");

        TranscriptionResponse response = restClient.post()
                .uri(audioUrl)
                .header("Authorization", "Bearer " + apiKey)
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(body)
                .retrieve()
                .body(TranscriptionResponse.class);

        if (response == null || response.text() == null
                || response.text().isBlank()) {
            throw new IllegalStateException(
                    "Nao foi possivel transcrever o audio");
        }

        return response.text();
    }

    public record TranscriptionResponse(String text) {
    }
}