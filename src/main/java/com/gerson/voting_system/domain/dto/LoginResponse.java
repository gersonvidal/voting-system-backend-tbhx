package com.gerson.voting_system.domain.dto;

public record LoginResponse(
        Long userId,
        String username,
        Integer remainingVotes) {
}