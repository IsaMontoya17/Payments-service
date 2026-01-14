package com.digitalhouse.payments_service.service;

import com.digitalhouse.payments_service.client.PaymentClient;
import com.digitalhouse.payments_service.entity.Payment;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private PublishNotification publishNotification;
    private PaymentClient paymentClient;

    public PaymentService(PublishNotification publishNotification, PaymentClient paymentClient) {
        this.publishNotification = publishNotification;
        this.paymentClient = paymentClient;
    }

    public void CrearPayment(Payment payment) {

        paymentClient.createPayment(payment);

        publishNotification.sendMessageToTopic(payment.getClientId());

    }
}
