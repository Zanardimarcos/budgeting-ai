package com.ossys.budgetingai.repository;

import com.ossys.budgetingai.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

}