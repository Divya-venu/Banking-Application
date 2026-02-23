package com.bank.service.impl;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.bank.dto.GeminiRequest;
import com.bank.dto.GeminiResponse;
import com.bank.entity.Prompt;
import com.bank.repo.ApiRepository;
import com.bank.service.ApiService;

@Service
public class ServiceImpl implements ApiService {

    @Autowired
    private ApiRepository apirepo;

    @Value("${gemini.api.key}")
    private String apiKey;

    private final WebClient webClient;

    public ServiceImpl() {
        this.webClient = WebClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com/v1")
                .build();
    }

    // =====================================================
    // 1️⃣ CORE METHOD → ACTUAL GEMINI AI CALL
    // =====================================================
    @Override
    public String generatedText(String prompt) {

        GeminiRequest.Part part = new GeminiRequest.Part(prompt);
        GeminiRequest.Content content =
                new GeminiRequest.Content(List.of(part), "user");
        GeminiRequest request =
                new GeminiRequest(List.of(content));

        GeminiResponse response = webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/models/gemini-2.5-flash:generateContent")
                        .queryParam("key", apiKey)
                        .build())
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GeminiResponse.class)
                .block();

        String answer = "No response from Gemini API.";

        if (response != null &&
            response.getCandidates() != null &&
            !response.getCandidates().isEmpty() &&
            response.getCandidates().get(0).getContent() != null &&
            !response.getCandidates().get(0).getContent().getParts().isEmpty()) {

            answer = response.getCandidates()
                    .get(0)
                    .getContent()
                    .getParts()
                    .get(0)
                    .getText();
        }

        // Save prompt & response to DB
        Prompt savedPrompt = new Prompt();
        savedPrompt.setPrompt(prompt);
        savedPrompt.setResponse(answer);
        apirepo.save(savedPrompt);

        return answer;
    }

    // =====================================================
    // 2️⃣ AI INTENT DETECTION (BANKING CHATBOT)
    // =====================================================
    @Override
    public String detectIntent(String userMessage) {

        String intentPrompt = """
        Classify the user intent into ONLY ONE word.
        Allowed values:
        BALANCE
        TRANSACTIONS
        LOAN
        HELP

        User message: "%s"
        """.formatted(userMessage);

        String intent = generatedText(intentPrompt)
                .toUpperCase()
                .trim();

        // Safety validation
        Set<String> allowed =
                Set.of("BALANCE", "TRANSACTIONS", "LOAN", "HELP");

        return allowed.contains(intent) ? intent : "HELP";
    }

    // =====================================================
    // 3️⃣ AI EXPLANATION METHOD (HUMAN FRIENDLY)
    // =====================================================
    @Override
    public String explain(String dataPrompt) {
        return generatedText(dataPrompt);
    }
}
