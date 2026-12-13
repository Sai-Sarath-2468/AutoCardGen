
package com.example.demo.service;

import com.example.demo.dto.ApplicationRequest;
import com.example.demo.dto.ApplicationResponse;
import com.example.demo.entity.Application;
import com.example.demo.entity.ApplicationStatus;
import com.example.demo.entity.VirtualCard;
import com.example.demo.exception.DuplicateApplicationException;
import com.example.demo.repository.ApplicationRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final EligibilityService eligibilityService;
    private final CardService cardService;

    public ApplicationService(
            ApplicationRepository applicationRepository,
            EligibilityService eligibilityService,
            CardService cardService) {

        this.applicationRepository = applicationRepository;
        this.eligibilityService = eligibilityService;
        this.cardService = cardService;
    }

    @Transactional
    public ApplicationResponse submitApplication(
            ApplicationRequest request) {

        // 1. Check for duplicate approved application
        boolean alreadyApproved =
                applicationRepository.existsByNationalIdAndStatus(
                        request.getNationalId(),
                        ApplicationStatus.APPROVED
                );

        if (alreadyApproved) {
            throw new DuplicateApplicationException(
                    "An approved application already exists for this National ID"
            );
        }

        // 2. Convert DTO into Entity
        Application application = new Application();

        application.setApplicantName(request.getApplicantName());
        application.setEmail(request.getEmail());
        application.setNationalId(request.getNationalId());
        application.setAnnualIncome(request.getAnnualIncome());
        application.setCreditScore(request.getCreditScore());

        // 3. Evaluate eligibility
        String rejectionReason =
                eligibilityService.evaluate(application);

        ApplicationResponse response;

        if (rejectionReason != null) {

            // 4. Reject application
            application.setStatus(ApplicationStatus.REJECTED);
            application.setRejectionReason(rejectionReason);

            application = applicationRepository.save(application);

            response = new ApplicationResponse(
                    application.getId(),
                    ApplicationStatus.REJECTED,
                    null,
                    null,
                    null,
                    rejectionReason
            );

        } else {

            // 5. Approve application
            application.setStatus(ApplicationStatus.APPROVED);

            application = applicationRepository.save(application);

            // 6. Generate virtual card
            VirtualCard card = cardService.generateCard(application);

            // 7. Construct response
            response = new ApplicationResponse(
                    application.getId(),
                    ApplicationStatus.APPROVED,
                    card.getId(),
                    card.getCardTier(),
                    card.getCreditLimit(),
                    null
            );
        }

        return response;
    }

    // Retrieve application by ID
    @Transactional(readOnly = true)
    public Application getApplication(Long applicationId) {

        return applicationRepository.findById(applicationId)
                .orElseThrow(() ->
                        new com.example.demo.exception.ResourceNotFoundException(
                                "Application not found with ID: " + applicationId
                        ));
    }
}
