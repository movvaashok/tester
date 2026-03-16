package com.truata.calibrate.api;

import java.time.OffsetDateTime;
import java.util.List;

public class SwaggerDataAssetRiskAssessmentSummary {

    private String id;
    private String name;
    private OffsetDateTime created;

    // New field: populated from AIRJob via getAIRJob()
    private SwaggerJobStatus status;

    private List<SwaggerDataAssetMitigationSummary> mitigatedDataAssetSummaries;

    public String getId() { return id; }
    public SwaggerDataAssetRiskAssessmentSummary id(String id) { this.id = id; return this; }

    public String getName() { return name; }
    public SwaggerDataAssetRiskAssessmentSummary name(String name) { this.name = name; return this; }

    public OffsetDateTime getCreated() { return created; }
    public SwaggerDataAssetRiskAssessmentSummary created(OffsetDateTime created) { this.created = created; return this; }

    public SwaggerJobStatus getStatus() { return status; }
    public SwaggerDataAssetRiskAssessmentSummary status(SwaggerJobStatus status) { this.status = status; return this; }

    public List<SwaggerDataAssetMitigationSummary> getMitigatedDataAssetSummaries() {
        return mitigatedDataAssetSummaries;
    }
    public SwaggerDataAssetRiskAssessmentSummary mitigatedDataAssetSummaries(
            List<SwaggerDataAssetMitigationSummary> mitigatedDataAssetSummaries) {
        this.mitigatedDataAssetSummaries = mitigatedDataAssetSummaries;
        return this;
    }
}
