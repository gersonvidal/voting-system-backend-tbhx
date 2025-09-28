package com.gerson.voting_system.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.gerson.voting_system.domain.dto.AddVotesRequest;
import com.gerson.voting_system.domain.dto.RevokeVotesRequest;
import com.gerson.voting_system.domain.dto.VoterRankingDto;
import com.gerson.voting_system.services.UserVoteService;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/votes")
public class UserVoteController {

    private final UserVoteService userVoteService;

    @PostMapping("/{heroId}/add")
    public ResponseEntity<Map<String, String>> addVotes(
            @PathVariable Long heroId,
            @Validated @RequestBody AddVotesRequest request) {
        userVoteService.addVotes(request.userId(), heroId, request.votesToAdd());
        return ResponseEntity.ok(Map.of("message", "Votes added successfully"));
    }

    @PostMapping("/{heroId}/revoke")
    public ResponseEntity<Map<String, Integer>> revokeVotes(
            @PathVariable Long heroId,
            @Validated @RequestBody RevokeVotesRequest request) {
        int votesRefunded = userVoteService.revokeAllVotes(request.userId(), heroId);
        return ResponseEntity.ok(Map.of("refunded", votesRefunded));
    }

    @GetMapping("/{heroId}/top-voters")
    public ResponseEntity<List<VoterRankingDto>> getVotersRankingByHero(@PathVariable Long heroId) {
        return ResponseEntity.ok(userVoteService.getVotersRankingByHero(heroId, 5));
    }
}