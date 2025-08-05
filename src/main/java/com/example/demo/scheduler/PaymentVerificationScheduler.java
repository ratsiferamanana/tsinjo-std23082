package com.example.demo.scheduler;

import com.example.demo.service.TsinjoService;
import com.example.demo.service.VolaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PaymentVerificationScheduler {
    private final TsinjoService tsinjoService;
    private final VolaService volaService;

    public PaymentVerificationScheduler(TsinjoService tsinjoService,
                                        VolaService volaService) {
        this.tsinjoService = tsinjoService;
        this.volaService = volaService;
    }

    @Scheduled(fixedRate = 60000) // Toutes les minutes
    public void verifyPendingPayments() {
        tsinjoService.getVerifyingDonations().forEach(donation -> {
            try {
                var updatedPayment = volaService.verifyPayment(
                        donation.getPayment().getPspPaymentId(),
                        donation.getDonor().getEmail()
                );

                tsinjoService.updateDonationStatus(
                        donation.getId(),
                        updatedPayment.getVerificationStatus()
                );
            } catch (Exception e) {
                // Log l'erreur mais continue avec les autres paiements
                System.err.println("Erreur lors de la vérification du paiement " +
                        donation.getId() + ": " + e.getMessage());
            }
        });
    }
}