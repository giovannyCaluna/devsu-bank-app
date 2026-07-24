package com.devsu.hackerearth.backend.account.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Entity
@Table(name = "account")
public class Account extends Base {

    @NotBlank(message = "Account number is required")
    @Size(max = 50, message = "Account number must not exceed 50 characters")
    private String number;

    @NotBlank(message = "Account type is required")
    @Size(max = 30, message = "Account type must not exceed 30 characters")
    private String type;

    @DecimalMin(value = "0.0", inclusive = true, message = "Initial amount must be greater than or equal to 0")
    private double initialAmount;

    @NotNull(message = "Active status is required")
    private Boolean isActive;

    @NotNull(message = "Client id is required")
    @Column(name = "client_id", nullable = false)
    private Long clientId;

    @DecimalMin(value = "0.0", inclusive = true, message = "Current balance must be greater than or equal to 0")
    @Column(name = "current_balance")
    private double currentBalance;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getInitialAmount() {
        return initialAmount;
    }

    public void setInitialAmount(double initialAmount) {
        this.initialAmount = initialAmount;
    }

    public boolean isActive() {
        return Boolean.TRUE.equals(isActive);
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(double currentBalance) {
        this.currentBalance = currentBalance;
    }
}