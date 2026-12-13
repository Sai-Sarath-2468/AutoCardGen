
package com.example.demo.service;

import com.example.demo.dto.ActivationResponse;
import com.example.demo.dto.CardResponse;
import com.example.demo.entity.Application;
import com.example.demo.entity.CardTier;
import com.example.demo.entity.VirtualCard;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.VirtualCardRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.LocalDate;

@Service
public class CardService {

    private final VirtualCardRepository cardRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    private final SecureRandom secureRandom = new SecureRandom();

    public CardService(
            VirtualCardRepository cardRepository,
            BCryptPasswordEncoder passwordEncoder) {
        this.cardRepository = cardRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Generate virtual card
    @Transactional
    public VirtualCard generateCard(Application application) {

        VirtualCard card = new VirtualCard();

        card.setApplication(application);
        card.setCardNumber(generateCardNumber());
        card.setCvv(generateCVV());
        card.setExpiryDate(LocalDate.now().plusYears(5));

        if (application.getAnnualIncome()
                .compareTo(new BigDecimal("80000")) >= 0) {

            card.setCardTier(CardTier.PREMIUM);
            card.setCreditLimit(new BigDecimal("10000"));

        } else {

            card.setCardTier(CardTier.STANDARD);
            card.setCreditLimit(new BigDecimal("3000"));
        }

        card.setActive(false);

        return cardRepository.save(card);
    }

    // Generate unique 16-digit card number
    private String generateCardNumber() {

        String cardNumber;

        do {
            StringBuilder number = new StringBuilder();

            // First digit must not be zero
            number.append(secureRandom.nextInt(9) + 1);

            for (int i = 1; i < 16; i++) {
                number.append(secureRandom.nextInt(10));
            }

            cardNumber = number.toString();

        } while (cardRepository.existsByCardNumber(cardNumber));

        return cardNumber;
    }

    // Generate 3-digit CVV
    private String generateCVV() {
        return String.valueOf(secureRandom.nextInt(900) + 100);
    }

    // Activate virtual card
    @Transactional
    public ActivationResponse activateCard(Long cardId, String pin) {

        VirtualCard card = cardRepository.findById(cardId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Virtual card not found with ID: " + cardId));

        if (card.isActive()) {
            throw new IllegalStateException(
                    "Card is already activated");
        }

        // Hash PIN using BCrypt
        String hashedPin = passwordEncoder.encode(pin);

        card.setPinHash(hashedPin);
        card.setActive(true);

        cardRepository.save(card);

        return new ActivationResponse(
                "Card activated successfully");
    }

    // Return safe card details
    @Transactional(readOnly = true)
    public CardResponse getCard(Long cardId) {

        VirtualCard card = cardRepository.findById(cardId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Virtual card not found with ID: " + cardId));

        return new CardResponse(
                card.getId(),
                maskCardNumber(card.getCardNumber()),
                card.getExpiryDate(),
                card.getCardTier(),
                card.getCreditLimit(),
                card.isActive()
        );
    }

    private String maskCardNumber(String cardNumber) {
        return "************" +
                cardNumber.substring(12);
    }
}
