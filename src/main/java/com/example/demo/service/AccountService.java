package com.example.demo.service;

import com.example.demo.entity.Account;
import com.example.demo.entity.Transaction;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class AccountService {
    @Autowired private AccountRepository accountRepository;
    @Autowired private TransactionRepository transactionRepository;

    public BigDecimal getBalance(String accountNumber) {
        return accountRepository.findById(accountNumber)
                .map(Account::getBalance)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Transactional
    public void transferMoney(String fromAcc, String toAcc, BigDecimal amount) {
        Account sender = accountRepository.findById(fromAcc)
                .orElseThrow(() -> new RuntimeException("Sender not found"));
        Account receiver = accountRepository.findById(toAcc)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        // Use .getBalance() as defined in your Account entity
        if (sender.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        sender.setBalance(sender.getBalance().subtract(amount));
        receiver.setBalance(receiver.getBalance().add(amount));

        accountRepository.save(sender);
        accountRepository.save(receiver);

        // --- FIXED TRANSACTION RECORDING (Using Manual Setters) ---
        Transaction tx = new Transaction();
        tx.setSenderAccount(fromAcc);
        tx.setReceiverAccount(toAcc);
        tx.setAmount(amount);
        tx.setStatus("SUCCESS");
        tx.setTimestamp(LocalDateTime.now());
        
        transactionRepository.save(tx);
    }
}