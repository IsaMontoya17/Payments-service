package com.digitalhouse.payments_service.client;

import com.digitalhouse.payments_service.entity.Payment;
import org.springframework.stereotype.Service;

@Service
public class PaymentClient {

    public Boolean createPayment(Payment payment) {
        //ejecuta una llamada a un servicio externo para crear el pago

        return true;
    }
}