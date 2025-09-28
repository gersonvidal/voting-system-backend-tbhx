package com.gerson.voting_system.domain.dto;

public record VoterRankingDto(
        Long userId,
        String username,
        String image,
        int votesGiven) {
}