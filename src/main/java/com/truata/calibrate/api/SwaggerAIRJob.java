package com.truata.calibrate.api;

import java.util.ArrayList;
import java.util.List;

public class SwaggerAIRJob {

    private Long numberOfRows;
    private List<String> selectedColumns = new ArrayList<>();
    private List<String> biasTargets = new ArrayList<>();
    private String mlTarget;
    private SwaggerJobEnum jobType;

    public Long getNumberOfRows() { return numberOfRows; }
    public SwaggerAIRJob numberOfRows(Long numberOfRows) { this.numberOfRows = numberOfRows; return this; }

    public List<String> getSelectedColumns() { return selectedColumns; }
    public SwaggerAIRJob selectedColumns(List<String> selectedColumns) { this.selectedColumns = selectedColumns; return this; }

    public List<String> getBiasTargets() { return biasTargets; }
    public SwaggerAIRJob biasTargets(List<String> biasTargets) { this.biasTargets = biasTargets; return this; }

    public String getMlTarget() { return mlTarget; }
    public SwaggerAIRJob mlTarget(String mlTarget) { this.mlTarget = mlTarget; return this; }

    public SwaggerJobEnum getJobType() { return jobType; }
    public SwaggerAIRJob jobType(SwaggerJobEnum jobType) { this.jobType = jobType; return this; }
}
