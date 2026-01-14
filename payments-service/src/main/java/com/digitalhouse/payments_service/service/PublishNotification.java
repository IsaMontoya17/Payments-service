package com.digitalhouse.payments_service.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class PublishNotification {

    // Inyectamos RabbitTemplate para enviar mensajes a RabbitMQ
    private RabbitTemplate rabbitTemplate;

    // Constructor con inyección de dependencias
    public PublishNotification(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Método para enviar un mensaje a un exchange/topic
    public void sendMessageToTopic(String message) {
        rabbitTemplate.convertAndSend("send-notification", message);
    }
}
