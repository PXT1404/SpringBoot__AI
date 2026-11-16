package com.iot.spring_learning_demo.payment;

import com.iot.spring_learning_demo.dto.PaymentRequest;
import com.iot.spring_learning_demo.dto.PaymentResponse;
import org.springframework.stereotype.Component;

@Component("e_wallet")
public class EWalletPaymentGateway implements PaymentGateway{
    @Override
    public PaymentResponse payment(PaymentRequest request) {
        System.out.println("Processing E-Wallet");

        return new PaymentResponse(
                request.orderId(),
                "E_WALLET",
                "SUCCESS",
                "Payment by E-Wallet successfully"
        );
    }
}
