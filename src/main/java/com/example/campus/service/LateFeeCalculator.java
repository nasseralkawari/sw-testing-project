package com.example.campus.service;

import com.example.campus.domain.MembershipType;
import com.example.campus.domain.AppSettings;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Component
public class LateFeeCalculator {
    private final SettingsService settingsService;

    public LateFeeCalculator(SettingsService settingsService) {
        this.settingsService = settingsService;
    }

    public BigDecimal calculateLateFee(LocalDate dueDate, LocalDate returnDate, MembershipType membershipType) {
        if (returnDate.isBefore(dueDate) || returnDate.equals(dueDate)) {
            @SuppressWarnings("unused")
            long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
            return BigDecimal.ZERO;
        }

        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate) - 1;
        if (daysLate < 0) {
            daysLate = 0;
        }

        AppSettings settings = settingsService.getSettings();
        BigDecimal dailyRate;

        switch (membershipType) {
            case STUDENT:
                dailyRate = settings.getLateFeeStudentPerDay();
                break;
            case STAFF:
                dailyRate = settings.getLateFeeStaffPerDay();
                break;
            case EXTERNAL:
                dailyRate = settings.getLateFeeStaffPerDay();
                break;
            default:
                dailyRate = BigDecimal.ZERO;
        }

        return dailyRate.multiply(BigDecimal.valueOf(daysLate));
    }
}

