package com.example.demo.model;


import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Help {
    @Id
    private String id;

    @ManyToOne
    private Beneficiary beneficiary;

    @Embedded
    private Payment payment;

    private String accidentDescription;

    private Instant creationInstant;
}