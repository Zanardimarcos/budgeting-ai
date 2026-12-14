package com.ossys.budgetingai.dto;

public record VoiceResponse(
        String transcription,
        String response
) {
}