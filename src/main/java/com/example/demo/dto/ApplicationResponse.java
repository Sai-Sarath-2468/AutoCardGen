
package com.example.demo.dto;

import com.example.demo.entity.ApplicationStatus;
import com.example.demo.entity.CardTier;
import java.math.BigDecimal;

public class ApplicationResponse {

    private Long applicationId;
    private ApplicationStatus status;
    private Long cardId;
    private CardTier cardTier;
    private BigDecimal creditLimit;
    private String rejectionReason;

    public ApplicationResponse() {
    }

    public ApplicationResponse(
            Long applicationId,
            ApplicationStatus status,
            Long cardId,
            CardTier cardTier,
            BigDecimal creditLimit,
            String rejectionReason) {

        this.applicationId = applicationId;
        this.status = status;
        this.cardId = cardId;
        this.cardTier = cardTier;
        this.creditLimit = creditLimit;
        this.rejectionReason = rejectionReason;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public Long getCardId() {
        return cardId;
    }

    public void setCardId(Long cardId) {
        this.cardId = cardId;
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

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }
}
