package com.system_project.distributedpaymentsystem.api.auth;

import java.util.Objects;
import java.util.UUID;

import jakarta.servlet.http.HttpServletRequest;

public final class AuthenticatedMerchantContext {

    public static final String ATTRIBUTE_NAME = "authenticatedMerchantId";

    private AuthenticatedMerchantContext() {
    }

    public static void setAuthenticatedMerchantId(HttpServletRequest request, UUID merchantId) {
        Objects.requireNonNull(request, "request must not be null");
        Objects.requireNonNull(merchantId, "merchantId must not be null");
        request.setAttribute(ATTRIBUTE_NAME, merchantId);
    }

    public static UUID getAuthenticatedMerchantId(HttpServletRequest request) {
        Objects.requireNonNull(request, "request must not be null");

        Object attribute = request.getAttribute(ATTRIBUTE_NAME);
        if (attribute instanceof UUID merchantId) {
            return merchantId;
        }

        throw new IllegalStateException("No authenticated merchant found on request");
    }

    public static void clearAuthenticatedMerchantId(HttpServletRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        request.removeAttribute(ATTRIBUTE_NAME);
    }
}
