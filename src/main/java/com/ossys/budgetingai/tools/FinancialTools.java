package com.ossys.budgetingai.tools;

import com.ossys.budgetingai.dto.FinancialSummary;
import com.ossys.budgetingai.dto.TransactionRequest;
import com.ossys.budgetingai.entity.Transaction;
import com.ossys.budgetingai.entity.TransactionType;
import com.ossys.budgetingai.service.TransactionService;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
public class FinancialTools {

    private final TransactionService service;

    public FinancialTools(TransactionService service) {
        this.service = service;
    }

    @Tool(description = "Consulta o saldo, receitas e despesas do usuario")
    public FinancialSummary consultarResumo() {
        return service.resumoFinanceiro();
    }

    @Tool(description = "Lista todas as transacoes financeiras")
    public List<Transaction> listarTransacoes() {
        return service.listarTodas();
    }

    @Tool(description = "Cadastra uma receita ou despesa financeira")
    public Transaction cadastrarTransacao(

            @ToolParam(description = "Descricao da transacao")
            String description,

            @ToolParam(description = "Valor positivo em reais")
            BigDecimal amount,

            @ToolParam(description = "INCOME para receita ou EXPENSE para despesa")
            TransactionType type,

            @ToolParam(description = "Data no formato yyyy-MM-dd")
            String date
    ) {

        if (description == null || description.isBlank()
                || description.length() > 255
                || amount == null
                || amount.signum() <= 0
                || amount.scale() > 2
                || amount.precision() - amount.scale() > 17
                || type == null
                || date == null) {

            throw new IllegalArgumentException("Dados invalidos");
        }

        TransactionRequest request = new TransactionRequest(
                description,
                amount,
                LocalDate.parse(date),
                type
        );

        return service.cadastrar(request);
    }
}