
package com.example.demo.dto;

import com.example.demo.entity.CardTier;
import java.math.BigDecimal;
import java.time.LocalDate;

public class CardResponse {

    private Long cardId;
    private String cardNumber;
    private LocalDate expiryDate;
    private CardTier cardTier;
    private BigDecimal creditLimit;
    private boolean active;

    public CardResponse() {
    }

    public CardResponse(
            Long cardId,
            String cardNumber,
            LocalDate expiryDate,
            CardTier cardTier,
            BigDecimal creditLimit,
            boolean active) {

        this.cardId = cardId;
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.cardTier = cardTier;
        this.creditLimit = creditLimit;
        this.active = active;
    }

    public Long getCardId() {
        return cardId;
    }

    public void setCardId(Long cardId) {
        this.cardId = cardId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public CardTier getCardTier() {
        return cardTier;
    }

    public void setCardTier(CardTier cardTier) {
        this.cardTier = cardTier;
    }

    public BigDecimal getCreditLimit() {
        return creditLimit;
    }

    public void setCreditLimit(BigDecimal creditLimit) {
        this.creditLimit = creditLimit;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
