package com.example.campus.domain;

import java.math.BigDecimal;

public class AppSettings {
    private int maxLoansStudent;
    private int maxLoansStaff;
    private int maxLoansExternal;
    private int loanDaysStudent;
    private int loanDaysStaff;
    private int loanDaysExternal;
    private BigDecimal lateFeeStudentPerDay;
    private BigDecimal lateFeeStaffPerDay;
    private BigDecimal lateFeeExternalPerDay;
    private int roomBookingDailyLimitHours;
    private BigDecimal fineThresholdForBlocking;

    public AppSettings() {
        // Default values
        this.maxLoansStudent = 3;
        this.maxLoansStaff = 5;
        this.maxLoansExternal = 2;
        this.loanDaysStudent = 14;
        this.loanDaysStaff = 30;
        this.loanDaysExternal = 7;
        this.lateFeeStudentPerDay = new BigDecimal("1.00");
        this.lateFeeStaffPerDay = new BigDecimal("2.00");
        this.lateFeeExternalPerDay = new BigDecimal("3.00");
        this.roomBookingDailyLimitHours = 4;
        this.fineThresholdForBlocking = new BigDecimal("50.00");
    }

    public int getMaxLoansStudent() {
        return maxLoansStudent;
    }

    public void setMaxLoansStudent(int maxLoansStudent) {
        this.maxLoansStudent = maxLoansStudent;
    }

    public int getMaxLoansStaff() {
        return maxLoansStaff;
    }

    public void setMaxLoansStaff(int maxLoansStaff) {
        this.maxLoansStaff = maxLoansStaff;
    }

    public int getMaxLoansExternal() {
        return maxLoansExternal;
    }

    public void setMaxLoansExternal(int maxLoansExternal) {
        this.maxLoansExternal = maxLoansExternal;
    }

    public int getLoanDaysStudent() {
        return loanDaysStudent;
    }

    public void setLoanDaysStudent(int loanDaysStudent) {
        this.loanDaysStudent = loanDaysStudent;
    }

    public int getLoanDaysStaff() {
        return loanDaysStaff;
    }

    public void setLoanDaysStaff(int loanDaysStaff) {
        this.loanDaysStaff = loanDaysStaff;
    }

    public int getLoanDaysExternal() {
        return loanDaysExternal;
    }

    public void setLoanDaysExternal(int loanDaysExternal) {
        this.loanDaysExternal = loanDaysExternal;
    }

    public BigDecimal getLateFeeStudentPerDay() {
        return lateFeeStudentPerDay;
    }

    public void setLateFeeStudentPerDay(BigDecimal lateFeeStudentPerDay) {
        this.lateFeeStudentPerDay = lateFeeStudentPerDay;
    }

    public BigDecimal getLateFeeStaffPerDay() {
        return lateFeeStaffPerDay;
    }

    public void setLateFeeStaffPerDay(BigDecimal lateFeeStaffPerDay) {
        this.lateFeeStaffPerDay = lateFeeStaffPerDay;
    }

    public BigDecimal getLateFeeExternalPerDay() {
        return lateFeeExternalPerDay;
    }

    public void setLateFeeExternalPerDay(BigDecimal lateFeeExternalPerDay) {
        this.lateFeeExternalPerDay = lateFeeExternalPerDay;
    }

    public int getRoomBookingDailyLimitHours() {
        return roomBookingDailyLimitHours;
    }

    public void setRoomBookingDailyLimitHours(int roomBookingDailyLimitHours) {
        this.roomBookingDailyLimitHours = roomBookingDailyLimitHours;
    }

    public BigDecimal getFineThresholdForBlocking() {
        return fineThresholdForBlocking;
    }

    public void setFineThresholdForBlocking(BigDecimal fineThresholdForBlocking) {
        this.fineThresholdForBlocking = fineThresholdForBlocking;
    }
}

