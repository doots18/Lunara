package com.example.Lunera.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(
    name = "daily_logs",
    uniqueConstraints = @UniqueConstraint(columnNames = {"account_id", "date"})
)
public class DailyLog {

    @Id
   // @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    private String accountId;

    private LocalDate date;

    private String mood;

    private Integer stressLevel; // 1–10

    private Double sleepHours;

    private Boolean cravings;

    private Boolean stressAte;

    private Boolean impulsiveAte;

    @Column(length = 700)
    private String notes;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public Integer getStressLevel() {
        return stressLevel;
    }

    public void setStressLevel(Integer stressLevel) {
        this.stressLevel = stressLevel;
    }

    public Double getSleepHours() {
        return sleepHours;
    }

    public void setSleepHours(Double sleepHours) {
        this.sleepHours = sleepHours;
    }

    public Boolean getCravings() {
        return cravings;
    }

    public void setCravings(Boolean cravings) {
        this.cravings = cravings;
    }

    public Boolean getStressAte() {
        return stressAte;
    }

    public void setStressAte(Boolean stressAte) {
        this.stressAte = stressAte;
    }

    public Boolean getImpulsiveAte() {
        return impulsiveAte;
    }

    public void setImpulsiveAte(Boolean impulsiveAte) {
        this.impulsiveAte = impulsiveAte;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

}
