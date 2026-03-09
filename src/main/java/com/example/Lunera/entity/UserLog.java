package com.example.Lunera.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "user_logs")
public class UserLog {

    @Id
    private String accountId;

    private double totalXp;

    private double dailyXp;

    private Integer level;

    private LocalDate lastXpReset;

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getTotalXp() {
        return totalXp;
    }

    public void setTotalXp(double totalXp) {
        this.totalXp = totalXp;
    }

    public double getDailyXp() {
        return dailyXp;
    }

    public void setDailyXp(double dailyXp) {
        this.dailyXp = dailyXp;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public LocalDate getLastXpReset() {
        return lastXpReset;
    }

    public void setLastXpReset(LocalDate lastXpReset) {
        this.lastXpReset = lastXpReset;
    }
}