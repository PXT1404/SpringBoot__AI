package com.iot.spring_learning_demo.payment;

import com.iot.spring_learning_demo.dto.PaymentRequest;
import com.iot.spring_learning_demo.dto.PaymentResponse;
import org.springframework.stereotype.Component;

@Component("card")
public class CardPaymentGateway implements PaymentGateway{
    @Override
    public PaymentResponse payment(PaymentRequest request) {
        System.out.println("Processing Card Payment");

        return new PaymentResponse(
                request.orderId(),
                "CARD",
                "SUCCESS",
                "Payment by Card successfully"
        );
    }
}
