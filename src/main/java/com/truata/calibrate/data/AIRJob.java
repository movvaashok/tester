package com.truata.calibrate.data;

import com.truata.calibrate.api.SwaggerAIRJob;
import com.truata.calibrate.api.SwaggerJobEnum;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public final class AIRJob extends Job<SwaggerAIRJob> {

    private Long numberOfRows;

    @lombok.Builder.Default
    private Set<String> selectedColumns = new HashSet<>();

    @lombok.Builder.Default
    private Set<String> biasTargets = new HashSet<>();

    private String mlTarget;

    @Deprecated(forRemoval = true)
    private Boolean algorithmSamplingEnabled;

    private SwaggerJobEnum jobType;

    private AIRJobReport report;

    public Long getNumberOfRows() { return numberOfRows; }
    public void setNumberOfRows(Long numberOfRows) { this.numberOfRows = numberOfRows; }

    public Set<String> getSelectedColumns() { return selectedColumns; }
    public void setSelectedColumns(Set<String> selectedColumns) { this.selectedColumns = selectedColumns; }

    public Set<String> getBiasTargets() { return biasTargets; }
    public void setBiasTargets(Set<String> biasTargets) { this.biasTargets = biasTargets; }

    public String getMlTarget() { return mlTarget; }
    public void setMlTarget(String mlTarget) { this.mlTarget = mlTarget; }

    public SwaggerJobEnum getJobType() { return jobType; }
    public void setJobType(SwaggerJobEnum jobType) { this.jobType = jobType; }

    public AIRJobReport getReport() { return report; }
    public void setReport(AIRJobReport report) { this.report = report; }

    @Override
    public SwaggerAIRJob toSwagger() {
        return new SwaggerAIRJob()
            .numberOfRows(numberOfRows)
            .selectedColumns(new ArrayList<>(selectedColumns))
            .biasTargets(new ArrayList<>(biasTargets))
            .mlTarget(mlTarget)
            .jobType(jobType);
    }
}
