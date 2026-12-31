package com.system_project.distributedpaymentsystem.service.payment;

import com.system_project.distributedpaymentsystem.api.payment.dto.CreatePaymentResponse;

public record CreatePaymentResult(CreatePaymentResponse response, boolean created) {
}
