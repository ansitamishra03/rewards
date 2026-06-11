package com.rewards.rewards.controller;

import com.rewards.rewards.entity.Reward;
import com.rewards.rewards.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rewards")
public class RewardController {

    @Autowired
    private RewardService rewardService;

    @GetMapping
    public Iterable<Reward> getAllRewards() {
        return rewardService.getAllRewards();
    }

    @PostMapping
    public Reward saveReward(@RequestBody Reward reward) {
        return rewardService.saveReward(reward);
    }

    @GetMapping("/points/{amount}")
    public long calculateRewardPoints(@PathVariable double amount) {
        return rewardService.calculateRewardPoints(amount);
    }
}