package com.rewards.rewards.dto;

public class RewardRequestDto {

    private String customerName;
    private Double amount;

    public RewardRequestDto() {
    }

    public RewardRequestDto(String customerName, Double amount) {
        this.customerName = customerName;
        this.amount = amount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}