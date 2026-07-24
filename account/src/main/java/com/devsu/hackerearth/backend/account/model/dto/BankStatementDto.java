package com.devsu.hackerearth.backend.account.model.dto;

import java.util.Date;

public class BankStatementDto {

    private Long clientId;
    private String accountNumber;
    private String accountType;
    private double initialAmount;
    private boolean isActive;
    private Date transactionDate;
    private String transactionType;
    private double amount;
    private double availableBalance;

    public BankStatementDto() {
    }

    public BankStatementDto(Long clientId, String accountNumber, String accountType, double initialAmount,
                            boolean isActive, Date transactionDate, String transactionType, double amount, double availableBalance) {
        this.clientId = clientId;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.initialAmount = initialAmount;
        this.isActive = isActive;
        this.transactionDate = transactionDate;
        this.transactionType = transactionType;
        this.amount = amount;
        this.availableBalance = availableBalance;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getInitialAmount() {
        return initialAmount;
    }

    public void setInitialAmount(double initialAmount) {
        this.initialAmount = initialAmount;
    }

    public boolean isActive() {
        return isActive;
    }

    public boolean getIsActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getAvailableBalance() {
        return availableBalance;
    }

    public void setAvailableBalance(double availableBalance) {
        this.availableBalance = availableBalance;
    }
}
