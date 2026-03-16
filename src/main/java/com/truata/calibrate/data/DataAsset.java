package com.truata.calibrate.data;

import com.truata.calibrate.api.SwaggerDataAssetMitigationSummary;
import com.truata.calibrate.api.SwaggerDataAssetRiskAssessmentSummary;

import java.time.OffsetDateTime;

public class DataAsset {

    private String id;
    private String name;
    private String tenantId;
    private String profileName;
    private String mitigationParentId;
    private String lastAIRJobId;
    private OffsetDateTime created;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getProfileName() { return profileName; }
    public void setProfileName(String profileName) { this.profileName = profileName; }

    public String getMitigationParentId() { return mitigationParentId; }
    public void setMitigationParentId(String mitigationParentId) { this.mitigationParentId = mitigationParentId; }

    public String getLastAIRJobId() { return lastAIRJobId; }
    public void setLastAIRJobId(String lastAIRJobId) { this.lastAIRJobId = lastAIRJobId; }

    public OffsetDateTime getCreated() { return created; }
    public void setCreated(OffsetDateTime created) { this.created = created; }

    public SwaggerDataAssetRiskAssessmentSummary toSwaggerRiskAssessmentSummary() {
        return new SwaggerDataAssetRiskAssessmentSummary()
            .id(this.id)
            .name(this.name)
            .created(this.created);
    }

    public SwaggerDataAssetMitigationSummary toSwaggerMitigationSummary() {
        return new SwaggerDataAssetMitigationSummary()
            .id(this.id)
            .name(this.name)
            .created(this.created);
    }
}
