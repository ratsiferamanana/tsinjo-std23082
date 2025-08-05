package com.example.demo.service;

import com.example.demo.model.Payment;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class VolaService {
    private final RestTemplate restTemplate;
    private final String volaBaseUrl = "https://42cwka3n4ifcp7ufheyrpmph240iuaxo.lambda-url.eu-west-3.on.aws";
    private final String apiKey = "13e46640-889f-4d59-b45b-62f4e9dd3830"; // À remplacer

    public VolaService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Payment verifyPayment(String pspPaymentId, String payerEmail) {
        String url = UriComponentsBuilder.fromHttpUrl(volaBaseUrl + "/payment")
                .queryParam("apiKey", apiKey)
                .queryParam("payerEmail", payerEmail)
                .queryParam("pspType", "ORANGE_MONEY")
                .queryParam("pspPaymentId", pspPaymentId)
                .toUriString();

        return restTemplate.getForObject(url, Payment.class);
    }

    public Payment createPayment(String pspPaymentId, String payerEmail) {
        String url = UriComponentsBuilder.fromHttpUrl(volaBaseUrl + "/payment")
                .queryParam("apiKey", apiKey)
                .queryParam("payerEmail", payerEmail)
                .queryParam("pspType", "ORANGE_MONEY")
                .queryParam("pspPaymentId", pspPaymentId)
                .toUriString();

        return restTemplate.postForObject(url, null, Payment.class);
    }
}