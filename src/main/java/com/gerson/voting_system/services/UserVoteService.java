package com.gerson.voting_system.services;

import java.util.List;

import com.gerson.voting_system.domain.dto.VoterRankingDto;

public interface UserVoteService {
    void addVotes(Long userId, Long heroId, int votesToAdd);

    int revokeAllVotes(Long userId, Long heroId);

    List<VoterRankingDto> getVotersRankingByHero(Long heroId, int limit);
}