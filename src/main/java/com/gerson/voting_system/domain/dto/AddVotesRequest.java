package com.gerson.voting_system.domain.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AddVotesRequest(
        @NotNull Long userId,
        @Min(1) int votesToAdd) {
}