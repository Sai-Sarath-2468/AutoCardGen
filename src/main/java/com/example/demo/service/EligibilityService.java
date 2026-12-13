
package com.example.demo.service;

import com.example.demo.entity.Application;
import org.springframework.stereotype.Service;

@Service
public class EligibilityService {

    public String evaluate(Application application) {

        if (application.getCreditScore() < 600) {
            return "Credit score is below 600";
        }

        if (application.getAnnualIncome()
                .compareTo(new java.math.BigDecimal("20000")) < 0) {
            return "Annual income is below 20000";
        }

        return null;
    }

    public boolean isEligible(Application application) {
        return evaluate(application) == null;
    }
}
