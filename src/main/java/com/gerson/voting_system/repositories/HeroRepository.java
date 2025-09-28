package com.gerson.voting_system.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.gerson.voting_system.domain.entities.Hero;

public interface HeroRepository extends JpaRepository<Hero, Long> {

    @Query("""
                select h.id, h.name, h.image, coalesce(sum(uv.votesGiven), 0)
                from Hero h
                left join UserVote uv on uv.hero.id = h.id
                group by h.id, h.name, h.image
                order by coalesce(sum(uv.votesGiven), 0) desc, h.name asc
            """)
    List<Object[]> findHeroRanking();
}