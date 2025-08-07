package com.example.InfluenceurMarque.service;

public interface EmailService {
    void sendRegistrationEmail(String toEmail, String link) throws Exception;
}
