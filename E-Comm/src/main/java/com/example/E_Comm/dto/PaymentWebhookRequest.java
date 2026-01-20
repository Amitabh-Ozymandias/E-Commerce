package com.example.E_Comm.dto;

public class PaymentWebhookRequest {

    private Payload payload;

    public Payload getPayload() {
        return payload;
    }
    public void setPayload(Payload payload) {
        this.payload = payload;
    }

    public static class Payload {
        private Payment payment;

        public Payment getPayment() {
            return payment;
        }
        public void setPayment(Payment payment) {
            this.payment = payment;
        }
    }

    public static class Payment {
        private String id;
        private String status;

        public String getId() {
            return id;
        }
        public void setId(String id) {
            this.id = id;
        }

        public String getStatus() {
            return status;
        }
        public void setStatus(String status) {
            this.status = status;
        }
    }
}
