package com.truata.calibrate.data;

import com.truata.calibrate.api.SwaggerJobStatus;

public class AIRMitigationJob {

    private String id;
    private String tenantId;
    private SwaggerJobStatus status;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public SwaggerJobStatus getStatus() { return status; }
    public void setStatus(SwaggerJobStatus status) { this.status = status; }
}
