package com.bluewall.order.dto;

import java.util.List;

public class CheckoutRequest {

    private String shippingAddressId;
    private String billingAddressId;
    private String paymentMethod;

    private List<PrescriptionMapping> prescriptionMappings;

    public CheckoutRequest() {
    }

    public String getShippingAddressId() {
        return shippingAddressId;
    }

    public void setShippingAddressId(String shippingAddressId) {
        this.shippingAddressId = shippingAddressId;
    }

    public String getBillingAddressId() {
        return billingAddressId;
    }

    public void setBillingAddressId(String billingAddressId) {
        this.billingAddressId = billingAddressId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public List<PrescriptionMapping> getPrescriptionMappings() {
        return prescriptionMappings;
    }

    public void setPrescriptionMappings(List<PrescriptionMapping> prescriptionMappings) {
        this.prescriptionMappings = prescriptionMappings;
    }

    public static class PrescriptionMapping {

        private String productId;
        private String prescriptionId;

        public PrescriptionMapping() {
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getPrescriptionId() {
            return prescriptionId;
        }

        public void setPrescriptionId(String prescriptionId) {
            this.prescriptionId = prescriptionId;
        }
    }
}
