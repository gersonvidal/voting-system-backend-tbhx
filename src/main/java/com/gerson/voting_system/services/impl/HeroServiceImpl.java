package com.gerson.voting_system.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gerson.voting_system.domain.dto.HeroRankingDto;
import com.gerson.voting_system.repositories.HeroRepository;
import com.gerson.voting_system.services.HeroService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HeroServiceImpl implements HeroService {

    private final HeroRepository heroRepository;

    @Override
    public List<HeroRankingDto> getHeroRanking() {
        return heroRepository.findHeroRanking().stream()
                .map(row -> new HeroRankingDto(
                        (Long) row[0], // h.id
                        (String) row[1], // h.name
                        (String) row[2], // h.image
                        ((Number) row[3]).intValue() // totalVotes
                ))
                .toList();
    }
}