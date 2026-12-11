package com.baddiesatbat.model;



public class Playbook {
    private String id;
    private SkillLevel skillLevel;
    private String title;
    private String baddieExplanation;
    private String liveGameTip;
    private String mlbCitation;

    //Constructor
    public Playbook(String id, SkillLevel skillLevel, 
        String title, String baddieExplanation, String liveGameTip, String mlbCitation) {
        this.id = id;
        this.skillLevel = skillLevel;
        this.title = title;
        this.baddieExplanation = baddieExplanation;
        this.liveGameTip = liveGameTip;
        this.mlbCitation = mlbCitation;
    }
    //Getters 
    public String getId() {
        return id;
    }

    public SkillLevel getSkillLevel() {
        return skillLevel;
    }

    public String getTitle() {
        return title; 
    }

    public String getBaddieExplanation() {
        return baddieExplanation;
    }

    public String getLiveGameTip() {
        return liveGameTip;
    }

    public String getMlbCitation() {
        return mlbCitation;
    }

    //Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setSkillLevel(SkillLevel skillLevel) {
        this.skillLevel = skillLevel;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setBaddieExplanation(String baddieExplanation) {
        this.baddieExplanation = baddieExplanation;
    }

    public void setLiveGameTip(String liveGameTip) {
        this.liveGameTip = liveGameTip;
    }

    public void setMlbCitation(String mlbCitation) {
        this.mlbCitation = mlbCitation;
    }

}
