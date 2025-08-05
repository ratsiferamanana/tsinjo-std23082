package com.example.demo.model;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class Payment {
    private String pspPaymentId;
    private String pspType;
    private Integer amount;
    private Instant paymentInstant;
    private String verificationStatus;
}