package com.rewards.rewards.dto;

public class RewardResponseDto {

    private String customerName;
    private long rewardPoints;

    public RewardResponseDto() {
    }

    public RewardResponseDto(String customerName, long rewardPoints) {
        this.customerName = customerName;
        this.rewardPoints = rewardPoints;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public long getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(long rewardPoints) {
        this.rewardPoints = rewardPoints;
    }
}