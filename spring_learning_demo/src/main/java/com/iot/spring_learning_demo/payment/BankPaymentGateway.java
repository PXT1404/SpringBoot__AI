package com.iot.spring_learning_demo.payment;

import com.iot.spring_learning_demo.dto.PaymentRequest;
import com.iot.spring_learning_demo.dto.PaymentResponse;
import org.springframework.stereotype.Component;

@Component ("bank_transfer")
public class BankPaymentGateway implements PaymentGateway{
    @Override
    public PaymentResponse payment(PaymentRequest request) {
        System.out.println("Processing Bank Transfer");

        return new PaymentResponse(
                request.orderId(),
                "BANK_TRANSFER",
                "SUCCESS",
                "Payment by Bank Transfer successfully"
        );
    }
}
