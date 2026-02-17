package com.example.app.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

public class CountryStatistic {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;
    
    @Column(name = "statistic_year")
    private Integer statisticYear;
    
    @Column(name = "gdp_usd")
    private Long gdpUsd;
    
    @Column(name = "gdp_per_capita_usd")
    private Double gdpPerCapitaUsd;
    
    @Column(name = "unemployment_rate")
    private Double unemploymentRate;
    
    @Column(name = "inflation_rate")
    private Double inflationRate;
    
    @Column(name = "life_expectancy")
    private Double lifeExpectancy;
    
    @Column(name = "literacy_rate")
    private Double literacyRate;
    
    @Column(name = "created_at")
    private Instant createdAt;
    
    @Column(name = "updated_at")
    private Instant updatedAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}