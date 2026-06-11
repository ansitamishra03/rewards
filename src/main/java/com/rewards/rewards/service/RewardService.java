package com.rewards.rewards.service;

import com.rewards.rewards.entity.Reward;
import com.rewards.rewards.repository.RewardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RewardService {

    @Autowired
    private RewardRepository rewardRepository;

    public List<Reward> getAllRewards() {
        return rewardRepository.findAll();
    }

    public Reward saveReward(Reward reward) {
        return rewardRepository.save(reward);
    }

    public long calculateRewardPoints(double amount) {

        if (amount <= 50) {
            return 0;
        }

        if (amount <= 100) {
            return (long) (amount - 50);
        }

        return (long) (50 + ((amount - 100) * 2));
    }
}