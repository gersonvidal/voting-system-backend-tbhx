package com.gerson.voting_system.domain.dto;

public record HeroRankingDto(
        Long id,
        String name,
        String image,
        int totalVotes) {
}