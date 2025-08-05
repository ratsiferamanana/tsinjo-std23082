package com.example.demo.repository;

import com.example.demo.model.Donation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DonationRepository extends JpaRepository<Donation, String> {
    List<Donation> findAllByOrderByCreationInstantDesc();

    @Query("SELECT d FROM Donation d WHERE d.payment.verificationStatus = 'VERIFYING'")
    List<Donation> findByPaymentVerificationStatus(String status);
}