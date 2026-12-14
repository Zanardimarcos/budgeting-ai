package com.ossys.budgetingai.controller;

import com.ossys.budgetingai.dto.FinancialSummary;
import com.ossys.budgetingai.dto.TransactionRequest;
import com.ossys.budgetingai.entity.Transaction;
import com.ossys.budgetingai.service.TransactionService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction cadastrar(
            @Valid @RequestBody TransactionRequest request) {

        return service.cadastrar(request);
    }

    @GetMapping
    public List<Transaction> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public Transaction buscarPorId(@PathVariable("id") Long id) {
        return service.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Transação não encontrada"
                ));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("id") Long id) {
        buscarPorId(id);
        service.excluir(id);
    }

    @GetMapping("/summary")
    public FinancialSummary resumoFinanceiro() {
        return service.resumoFinanceiro();
    }
}