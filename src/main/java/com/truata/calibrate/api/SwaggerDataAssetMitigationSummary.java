package com.truata.calibrate.api;

import java.time.OffsetDateTime;

public class SwaggerDataAssetMitigationSummary {

    private String id;
    private String name;
    private OffsetDateTime created;
    private SwaggerJobStatus airJobStatus;

    public String getId() { return id; }
    public SwaggerDataAssetMitigationSummary id(String id) { this.id = id; return this; }

    public String getName() { return name; }
    public SwaggerDataAssetMitigationSummary name(String name) { this.name = name; return this; }

    public OffsetDateTime getCreated() { return created; }
    public SwaggerDataAssetMitigationSummary created(OffsetDateTime created) { this.created = created; return this; }

    public SwaggerJobStatus getAirJobStatus() { return airJobStatus; }
    public void setAirJobStatus(SwaggerJobStatus airJobStatus) { this.airJobStatus = airJobStatus; }
}
