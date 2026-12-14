package com.ossys.budgetingai.dto;

import com.ossys.budgetingai.entity.TransactionType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRequest(

        @NotBlank(message = "Informe a descrição")
        String description,

        @NotNull(message = "Informe o valor")
        @DecimalMin(value = "0.01",
                message = "O valor deve ser positivo")
        @Digits(integer = 17, fraction = 2)
        BigDecimal amount,

        @NotNull(message = "Informe a data")
        LocalDate date,

        @NotNull(message = "Informe o tipo")
        TransactionType type

) {
}