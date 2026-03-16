package com.truata.calibrate.service;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

/**
 * Request-scoped bean holding the current authenticated user's context.
 * NOTE: Because this is ThreadLocal/request-scoped, async calls (CompletableFuture,
 * parallelStream) must NOT call getTenantId() on a different thread — the value
 * will be null. Capture tenantId before entering async code if needed.
 */
@Component
@RequestScope
public class CurrentUser {

    private String tenantId;

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }
}
