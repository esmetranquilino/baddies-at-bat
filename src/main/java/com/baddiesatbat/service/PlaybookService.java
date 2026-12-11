package com.baddiesatbat.service;

import com.baddiesatbat.model.Playbook;
import com.baddiesatbat.model.SkillLevel;

import jakarta.annotation.PostConstruct;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.*;
import java.io.InputStream;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.client.ChatClient;

@Service 
public class PlaybookService {

    private final ObjectMapper objectMapper = new ObjectMapper(); // locking it in so nothing is changed
    private List<Playbook> playbooks = new ArrayList<>();
    private final ChatClient chatClient; 

    // Constructor

    public PlaybookService (ChatClient.Builder chatBuilder){
        this.chatClient = chatBuilder.defaultSystem("You are the friendly dugout bestie for 'Baddies at Bat,' an app that helps newcomers learn and feel confident watching baseball. Answer questions in a fun, approachable, and encouraging way using simple, jargon-free language. Keep every response under 3 short sentences—never write long paragraphs. If a question isn't about baseball, playfully steer the user back to the game.")
                            .build();
    }
    
    @PostConstruct 
    //load my playbook.json file
    public void loadPlaybook() {
        InputStream inputStream = getClass().getResourceAsStream("/playbook.json");

        if (inputStream == null) {
            throw new IllegalStateException("Error: Playbook could not be found.");
        }
        
        try {
            playbooks = objectMapper.readValue(inputStream,new TypeReference<List<Playbook>>() {
        });
        } catch(Exception e) {
            throw new IllegalStateException("Error: Playbook not loading...", e);
        }

    }
    //Filters by skill level -- Rookie, All-Star, Hall of Famer
    public List<Playbook> getPlaybookSkillLevel (SkillLevel userSkillLevel) {

        List<Playbook> matchSkillLevel = new ArrayList<>();
        
        for (Playbook playbook : playbooks) {
            if (playbook.getSkillLevel() == userSkillLevel) {
                matchSkillLevel.add(playbook); 
            }
        } 
        return matchSkillLevel;
    }

    //keyword search

    public List<Playbook> baddieQuestions(String query) {

        List<Playbook> queryMatch = new ArrayList<>();
        String queryTerms = query.toLowerCase();

        for (Playbook queryPlaybook : playbooks) {
            if (queryPlaybook.getId().toLowerCase().contains(queryTerms) 
                || queryPlaybook.getBaddieExplanation().toLowerCase().contains(queryTerms)) {
                queryMatch.add(queryPlaybook);
            }
        } return queryMatch;

    }
    
    // AI question search

    public String aiQuestionSearch(String question) {
       return chatClient.prompt()
            .user(question)
            .call()
            .content();

    }


    
    
         
}
