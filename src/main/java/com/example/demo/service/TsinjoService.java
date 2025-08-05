package com.example.demo.service;


import com.example.demo.model.Beneficiary;
import com.example.demo.model.Donation;
import com.example.demo.model.Donor;
import com.example.demo.model.Help;

import com.example.demo.repository.BeneficiaryRepository;
import com.example.demo.repository.DonationRepository;
import com.example.demo.repository.DonorRepository;
import com.example.demo.repository.HelpRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TsinjoService {
    private final DonorRepository donorRepository;
    private final DonationRepository donationRepository;
    private final BeneficiaryRepository beneficiaryRepository;
    private final HelpRepository helpRepository;

    public TsinjoService(DonorRepository donorRepository,
                         DonationRepository donationRepository,
                         BeneficiaryRepository beneficiaryRepository,
                         HelpRepository helpRepository) {
        this.donorRepository = donorRepository;
        this.donationRepository = donationRepository;
        this.beneficiaryRepository = beneficiaryRepository;
        this.helpRepository = helpRepository;
    }

    @Transactional
    public void saveDonation(Donor donor, Donation donation) {
        donorRepository.save(donor);
        donationRepository.save(donation);
    }

    public List<Donation> getAllDonations() {
        return donationRepository.findAllByOrderByCreationInstantDesc();
    }

    public List<Help> getAllHelps() {
        return helpRepository.findAllByOrderByCreationInstantDesc();
    }

    @Transactional
    public void saveHelp(Beneficiary beneficiary, Help help) {
        beneficiaryRepository.save(beneficiary);
        helpRepository.save(help);
    }

    public List<Donation> getVerifyingDonations() {
        return donationRepository.findByPaymentVerificationStatus("VERIFYING");
    }

    @Transactional
    public void updateDonationStatus(String donationId, String status) {
        donationRepository.findById(donationId).ifPresent(donation -> {
            donation.getPayment().setVerificationStatus(status);
            donationRepository.save(donation);
        });
    }
}