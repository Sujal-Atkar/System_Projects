package com.system_project.distributedpaymentsystem.api.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;

class AuthenticatedMerchantContextTest {

    @Test
    void shouldSetAndGetAuthenticatedMerchant() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        UUID merchantId = UUID.randomUUID();

        AuthenticatedMerchantContext.setAuthenticatedMerchantId(request, merchantId);

        assertEquals(merchantId, AuthenticatedMerchantContext.getAuthenticatedMerchantId(request));
    }

    @Test
    void shouldClearAuthenticatedMerchant() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        AuthenticatedMerchantContext.setAuthenticatedMerchantId(request, UUID.randomUUID());

        AuthenticatedMerchantContext.clearAuthenticatedMerchantId(request);

        assertNull(request.getAttribute(AuthenticatedMerchantContext.ATTRIBUTE_NAME));
        assertThrows(IllegalStateException.class,
                () -> AuthenticatedMerchantContext.getAuthenticatedMerchantId(request));
    }

    @Test
    void shouldRejectNullArguments() {
        assertThrows(NullPointerException.class,
                () -> AuthenticatedMerchantContext.getAuthenticatedMerchantId(null));
        assertThrows(NullPointerException.class,
                () -> AuthenticatedMerchantContext.setAuthenticatedMerchantId(
                        new MockHttpServletRequest(), null));
    }
}
