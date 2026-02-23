package com.bank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bank.dto.ChatRequest;
import com.bank.service.ApiService;
import com.bank.service.impl.BankService;

@RestController
@RequestMapping("/ai-chat")
public class BankAIChatController {

    @Autowired
    private ApiService apiService;   // Your Gemini ServiceImpl

    @Autowired
    private BankService bankService;

    @PostMapping
    public String chat(@RequestBody ChatRequest request) {

        // 1️⃣ AI understands user intent
        String intent = apiService.detectIntent(request.getMessage());

        // 2️⃣ Backend decides action
        switch (intent) {

            case "BALANCE":
                Double balance =
                        bankService.getBalance(request.getUserId());

                return apiService.explain(
                        "User account balance is " + balance +
                        " rupees. Explain politely."
                );

            case "TRANSACTIONS":
                String txns =
                        bankService.getLastTransactions(request.getUserId());

                return apiService.explain(
                        "Explain these bank transactions clearly: " + txns
                );

            case "LOAN":
                boolean eligible =
                        bankService.checkLoanEligibility(request.getUserId());

                return apiService.explain(
                        eligible
                            ? "User is eligible for a loan. Explain loan options."
                            : "User is not eligible for a loan. Explain politely."
                );

            default:
                return apiService.explain(
                        "Answer this banking question: " +
                        request.getMessage()
                );
        }
    }
}
