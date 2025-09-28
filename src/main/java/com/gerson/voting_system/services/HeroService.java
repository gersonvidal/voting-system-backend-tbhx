package com.gerson.voting_system.services;

import java.util.List;

import com.gerson.voting_system.domain.dto.HeroRankingDto;

public interface HeroService {
    List<HeroRankingDto> getHeroRanking();
}