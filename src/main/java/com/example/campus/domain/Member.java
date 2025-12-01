package com.example.campus.domain;

import java.math.BigDecimal;

public class Member {
    private Long id;
    private String name;
    private String email;
    private MembershipType membershipType;
    private BigDecimal totalOutstandingFines;
    private AccountStatus accountStatus;

    public Member() {
        this.totalOutstandingFines = BigDecimal.ZERO;
        this.accountStatus = AccountStatus.ACTIVE;
    }

    public Member(Long id, String name, String email, MembershipType membershipType, BigDecimal totalOutstandingFines, AccountStatus accountStatus) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.membershipType = membershipType;
        this.totalOutstandingFines = totalOutstandingFines != null ? totalOutstandingFines : BigDecimal.ZERO;
        this.accountStatus = accountStatus != null ? accountStatus : AccountStatus.ACTIVE;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(MembershipType membershipType) {
        this.membershipType = membershipType;
    }

    public BigDecimal getTotalOutstandingFines() {
        return totalOutstandingFines;
    }

    public void setTotalOutstandingFines(BigDecimal totalOutstandingFines) {
        this.totalOutstandingFines = totalOutstandingFines;
    }

    public AccountStatus getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(AccountStatus accountStatus) {
        this.accountStatus = accountStatus;
    }
}

