
package com.ossys.budgetingai.service;

import com.ossys.budgetingai.dto.FinancialSummary;
import com.ossys.budgetingai.dto.TransactionRequest;
import com.ossys.budgetingai.entity.Transaction;
import com.ossys.budgetingai.entity.TransactionType;
import com.ossys.budgetingai.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public Transaction cadastrar(TransactionRequest request) {

        Transaction transaction = new Transaction();

        transaction.setDescription(request.description());
        transaction.setAmount(request.amount());
        transaction.setDate(request.date());
        transaction.setType(request.type());

        return repository.save(transaction);
    }

    public List<Transaction> listarTodas() {
        return repository.findAll();
    }

    public Optional<Transaction> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public FinancialSummary resumoFinanceiro() {

        List<Transaction> transactions = repository.findAll();

        BigDecimal income = transactions.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal expense = transactions.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal balance = income.subtract(expense);

        return new FinancialSummary(income, expense, balance);
    }
}