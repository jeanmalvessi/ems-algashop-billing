package com.algaworks.algashop.billing.application.order.snapshot;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

@Deprecated
public record PaymentSnapshot(
        @NotBlank String method,
        UUID creditCardId) {
}
