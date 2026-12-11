package com.baddiesatbat.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baddiesatbat.model.Playbook;
import com.baddiesatbat.model.SkillLevel;
import com.baddiesatbat.service.PlaybookService;

import java.util.*;

@RestController 
@RequestMapping("/api/playbook")
public class PlaybookController {
    
    private final PlaybookService playbookService;

    public PlaybookController(PlaybookService playbookService) {
        this.playbookService = playbookService;
    }

    @GetMapping
    public List<Playbook> getPlaybooks (@RequestParam SkillLevel skillLevel) {
        return playbookService.getPlaybookSkillLevel(skillLevel);
    }

    @GetMapping("/search")
    public List<Playbook> searchPlaybooks (@RequestParam String search) {
        return playbookService.baddieQuestions(search);
    }

    @GetMapping("/ai-search")
    public String searchWithAi (@RequestParam String userQuestion) {
        return playbookService.aiQuestionSearch(userQuestion);
    }
    
}
