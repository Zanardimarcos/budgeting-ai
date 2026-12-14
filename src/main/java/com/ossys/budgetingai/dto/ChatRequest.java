package com.ossys.budgetingai.dto;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(

        @NotBlank(message = "Informe uma mensagem")
        String message

) {
}