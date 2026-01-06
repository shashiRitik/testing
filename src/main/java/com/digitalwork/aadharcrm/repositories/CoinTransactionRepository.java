package com.digitalwork.aadharcrm.repositories;

import com.digitalwork.aadharcrm.entities.CoinTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoinTransactionRepository extends JpaRepository<CoinTransaction, Long> {
}
