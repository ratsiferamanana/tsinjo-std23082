package com.example.demo.controller;

import com.example.demo.model.Donation;
import com.example.demo.model.Donor;
import com.example.demo.model.Help;
import com.example.demo.model.Payment;
import com.example.demo.service.TsinjoService;
import com.example.demo.service.VolaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@Controller
public class TsinjoController {
    private final TsinjoService tsinjoService;
    private final VolaService volaService;

    public TsinjoController(TsinjoService tsinjoService, VolaService volaService) {
        this.tsinjoService = tsinjoService;
        this.volaService = volaService;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<Donation> donations = tsinjoService.getAllDonations();
        List<Help> helps = tsinjoService.getAllHelps();

        model.addAttribute("donations", donations);
        model.addAttribute("helps", helps);
        model.addAttribute("newDonation", new DonationForm());

        return "index";
    }

    @PostMapping("/donate")
    public String donate(@ModelAttribute DonationForm donationForm) {
        // Vérification du paiement avec Vola
        Payment payment = volaService.createPayment(
                donationForm.getPspPaymentId(),
                donationForm.getDonorEmail()
        );

        // Création du donateur et du don
        Donor donor = new Donor();
        donor.setEmail(donationForm.getDonorEmail());
        donor.setFullName(donationForm.getDonorFullName());

        Donation donation = new Donation();
        donation.setId("DON-" + Instant.now().toString());
        donation.setDonor(donor);
        donation.setPayment(payment);
        donation.setCreationInstant(Instant.now());

        tsinjoService.saveDonation(donor, donation);

        return "redirect:/";
    }

    public static class DonationForm {
        private String donorEmail;
        private String donorFullName;
        private String pspPaymentId;

        // Getters et setters

        public String getDonorEmail() {
            return donorEmail;
        }

        public void setDonorEmail(String donorEmail) {
            this.donorEmail = donorEmail;
        }

        public String getDonorFullName() {
            return donorFullName;
        }

        public void setDonorFullName(String donorFullName) {
            this.donorFullName = donorFullName;
        }

        public String getPspPaymentId() {
            return pspPaymentId;
        }

        public void setPspPaymentId(String pspPaymentId) {
            this.pspPaymentId = pspPaymentId;
        }
    }
}