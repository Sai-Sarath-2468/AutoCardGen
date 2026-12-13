
package com.example.demo.controller;

import com.example.demo.dto.ActivateCardRequest;
import com.example.demo.dto.ActivationResponse;
import com.example.demo.dto.CardResponse;
import com.example.demo.service.CardService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    // Activate virtual card
    @PostMapping("/{cardId}/activate")
    public ResponseEntity<ActivationResponse> activateCard(
            @PathVariable Long cardId,
            @Valid @RequestBody ActivateCardRequest request) {

        ActivationResponse response =
                cardService.activateCard(cardId, request.getPin());

        return ResponseEntity.ok(response);
    }

    // Retrieve virtual card details
    @GetMapping("/{cardId}")
    public ResponseEntity<CardResponse> getCard(
            @PathVariable Long cardId) {

        CardResponse response = cardService.getCard(cardId);

        return ResponseEntity.ok(response);
    }
}
