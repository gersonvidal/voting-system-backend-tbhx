package com.gerson.voting_system.domain.dto;

import jakarta.validation.constraints.NotNull;

public record RevokeVotesRequest(
        @NotNull Long userId) {
}
