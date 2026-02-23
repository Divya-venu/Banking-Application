package com.bank.service;

public interface ApiService {
    String generatedText(String prompt);
    String detectIntent(String userMessage);

    String explain(String dataPrompt);
}

