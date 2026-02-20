package com.test.api.model;

import java.util.List;

public class RulesDto {
    private List<String> rules;
    private String now;

    // Constructors
    public RulesDto() {}

    public RulesDto(List<String> rules, String now) {
        this.rules = rules;
        this.now = now;
    }

    // Getters and Setters
    public List<String> getRules() {
        return rules;
    }

    public void setRules(List<String> rules) {
        this.rules = rules;
    }

    public String getNow() {
        return now;
    }

    public void setNow(String now) {
        this.now = now;
    }
}