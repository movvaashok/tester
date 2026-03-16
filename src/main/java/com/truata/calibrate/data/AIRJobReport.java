package com.truata.calibrate.data;

public class AIRJobReport {

    private String reportId;

    public String getReportId() { return reportId; }
    public void setReportId(String reportId) { this.reportId = reportId; }

    public AIRJobReport toSwagger() {
        return this;
    }
}
