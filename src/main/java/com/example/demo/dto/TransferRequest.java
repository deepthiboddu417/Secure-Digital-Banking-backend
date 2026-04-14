package com.example.demo.dto;

import java.math.BigDecimal;

public class TransferRequest {
    private String fromAccount;
    private String toAccount;
    private BigDecimal amount;

    public TransferRequest() {} // Default constructor for JSON

    // GETTERS
    public String getFromAccount() { return fromAccount; }
    public String getToAccount() { return toAccount; }
    public BigDecimal getAmount() { return amount; }

    // SETTERS
    public void setFromAccount(String fromAcc) { this.fromAccount = fromAcc; }
    public void setToAccount(String toAcc) { this.toAccount = toAcc; }
    public void setAmount(BigDecimal amt) { this.amount = amt; }
}