package com.example.E_Comm.webhook;

import com.example.E_Comm.dto.PaymentWebhookRequest;
import com.example.E_Comm.services.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks")
public class PaymentWebhookController {

    private final PaymentService paymentService;

    public PaymentWebhookController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/payment")
    public String handleWebhook(@RequestBody PaymentWebhookRequest request) {

        String paymentId = request.getPayload().getPayment().getId();
        String status = request.getPayload().getPayment().getStatus();

        paymentService.updatePaymentStatus(paymentId, status);

        return "Webhook processed successfully";
    }
}
