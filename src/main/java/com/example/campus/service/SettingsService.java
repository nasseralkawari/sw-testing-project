package com.example.campus.service;

import com.example.campus.domain.AppSettings;
import org.springframework.stereotype.Service;

@Service
public class SettingsService {
    private final AppSettings settings = new AppSettings();

    public AppSettings getSettings() {
        return settings;
    }

    public void updateSettings(AppSettings newSettings) {
        settings.setMaxLoansStudent(newSettings.getMaxLoansStudent());
        settings.setMaxLoansStaff(newSettings.getMaxLoansStaff());
        settings.setMaxLoansExternal(newSettings.getMaxLoansExternal());
        settings.setLoanDaysStudent(newSettings.getLoanDaysStudent());
        settings.setLoanDaysStaff(newSettings.getLoanDaysStaff());
        settings.setLoanDaysExternal(newSettings.getLoanDaysExternal());
        settings.setLateFeeStudentPerDay(newSettings.getLateFeeStudentPerDay());
        settings.setLateFeeStaffPerDay(newSettings.getLateFeeStaffPerDay());
        settings.setLateFeeExternalPerDay(newSettings.getLateFeeExternalPerDay());
        settings.setRoomBookingDailyLimitHours(newSettings.getRoomBookingDailyLimitHours());
        settings.setFineThresholdForBlocking(newSettings.getFineThresholdForBlocking());
    }
}

