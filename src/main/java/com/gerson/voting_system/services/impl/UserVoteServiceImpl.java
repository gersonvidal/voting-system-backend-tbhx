package com.gerson.voting_system.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gerson.voting_system.domain.dto.VoterRankingDto;
import com.gerson.voting_system.domain.entities.Hero;
import com.gerson.voting_system.domain.entities.User;
import com.gerson.voting_system.domain.entities.UserVote;
import com.gerson.voting_system.repositories.HeroRepository;
import com.gerson.voting_system.repositories.UserRepository;
import com.gerson.voting_system.repositories.UserVoteRepository;
import com.gerson.voting_system.services.UserVoteService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserVoteServiceImpl implements UserVoteService {

    private final UserRepository userRepository;
    private final HeroRepository heroRepository;
    private final UserVoteRepository userVoteRepository;

    @Override
    @Transactional
    public void addVotes(Long userId, Long heroId, int votesToAdd) {
        validateAdditiveVotes(votesToAdd);

        User user = loadUser(userId);
        Hero hero = loadHero(heroId);
        UserVote existingUserVote = findExistingUserVote(userId, heroId);

        ensureSufficientVotesRemaining(user, votesToAdd);
        consumeRemainingVotes(user, votesToAdd);

        if (existingUserVote == null) {
            createVote(user, hero, votesToAdd);
        } else {
            incrementVote(existingUserVote, votesToAdd);
        }
    }

    @Override
    @Transactional
    public int revokeAllVotes(Long userId, Long heroId) {
        User user = loadUser(userId);
        UserVote existingUserVote = findExistingUserVote(userId, heroId);

        if (existingUserVote == null) {
            throw new EntityNotFoundException("No votes found for user " + userId + " and hero " + heroId);
        }

        int votesToRefund = existingUserVote.getVotesGiven();
        deleteVote(existingUserVote);
        refundRemainingVotes(user, votesToRefund);

        return votesToRefund;
    }

    @Override
    public List<VoterRankingDto> getVotersRankingByHero(Long heroId, int limit) {
        if (limit < 1) {
            throw new IllegalArgumentException("Limit can not be < 1");
        }

        return userVoteRepository.findVotersRankingByHero(heroId, PageRequest.of(0, limit)).stream()
                .map(row -> new VoterRankingDto(
                        (Long) row[0], // uv.user.id
                        (String) row[1], // uv.user.username
                        (String) row[2], // uv.user.image
                        ((Number) row[3]).intValue() // uv.votesGiven
                ))
                .toList();
    }

    private void validateAdditiveVotes(int votesToAdd) {
        if (votesToAdd < 1) {
            throw new IllegalArgumentException("Votes must be >= 1");
        }
    }

    private void ensureSufficientVotesRemaining(User user, int votesToAdd) {
        if (user.getRemainingVotes() < votesToAdd) {
            throw new IllegalArgumentException("Not enough remaining votes");
        }
    }

    private User loadUser(Long userId) {
        return userRepository.findById(userId).orElseThrow();
    }

    private Hero loadHero(Long heroId) {
        return heroRepository.findById(heroId).orElseThrow();
    }

    private UserVote findExistingUserVote(Long userId, Long heroId) {
        Optional<UserVote> userVote = userVoteRepository.findByUserIdAndHeroId(userId, heroId);
        return userVote.orElse(null);
    }

    private void consumeRemainingVotes(User user, int votesToAdd) {
        user.setRemainingVotes(user.getRemainingVotes() - votesToAdd);
        userRepository.save(user);
    }

    private void refundRemainingVotes(User user, int votesToRefund) {
        user.setRemainingVotes(user.getRemainingVotes() + votesToRefund);
        userRepository.save(user);
    }

    private void createVote(User user, Hero hero, int votesToAdd) {
        UserVote newUserVote = new UserVote();
        newUserVote.setUser(user);
        newUserVote.setHero(hero);
        newUserVote.setVotesGiven(votesToAdd);

        userVoteRepository.save(newUserVote);
    }

    private void incrementVote(UserVote existingUserVote, int votesToAdd) {
        existingUserVote.setVotesGiven(existingUserVote.getVotesGiven() + votesToAdd);
        userVoteRepository.save(existingUserVote);
    }

    private void deleteVote(UserVote existingUserVote) {
        userVoteRepository.delete(existingUserVote);
    }

}