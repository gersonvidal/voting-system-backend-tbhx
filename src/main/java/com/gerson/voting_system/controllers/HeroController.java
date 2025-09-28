package com.gerson.voting_system.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gerson.voting_system.domain.dto.HeroRankingDto;
import com.gerson.voting_system.services.HeroService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/heroes")
public class HeroController {

    private final HeroService heroService;

    @GetMapping("/ranking")
    public ResponseEntity<List<HeroRankingDto>> getRanking() {
        return ResponseEntity.ok(heroService.getHeroRanking());
    }
}