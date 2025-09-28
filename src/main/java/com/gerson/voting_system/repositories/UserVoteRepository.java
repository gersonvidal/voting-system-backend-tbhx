package com.gerson.voting_system.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.gerson.voting_system.domain.entities.UserVote;

public interface UserVoteRepository extends JpaRepository<UserVote, Long> {

    List<UserVote> findByUserId(Long userId);

    Optional<UserVote> findByUserIdAndHeroId(Long userId, Long heroId);

    List<UserVote> findByHeroId(Long heroId);

    @Query("""
                select uv.user.id, uv.user.username, uv.user.image, uv.votesGiven
                from UserVote uv
                where uv.hero.id = :heroId
                order by uv.votesGiven desc, uv.user.username asc
            """)
    List<Object[]> findVotersRankingByHero(Long heroId, Pageable pageable);
}