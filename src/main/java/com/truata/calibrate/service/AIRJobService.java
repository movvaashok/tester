package com.truata.calibrate.service;

import com.truata.calibrate.data.AIRJob;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

@Service
public class AIRJobService {

    private static final Logger log = LoggerFactory.getLogger(AIRJobService.class);

    // Simulates jobs repository (findByIdAndTenantId)
    private final Map<String, AIRJob> jobsStore = new ConcurrentHashMap<>();

    private final CurrentUser currentUser;

    public AIRJobService(CurrentUser currentUser) {
        this.currentUser = currentUser;
    }

    /**
     * Fetches an AIRJob by jobId scoped to the current user's tenant.
     * Visibility is public so DataAssetService can call it to populate
     * the status field on SwaggerDataAssetRiskAssessmentSummary.
     */
    public AIRJob getAIRJob(String jobId) {
        return Optional.ofNullable(jobsStore.get(jobId))
            .filter(job -> currentUser.getTenantId().equals(job.getTenantId()))
            .orElseThrow(jobNotFound(jobId));
    }

    private Supplier<RuntimeException> jobNotFound(String jobId) {
        return () -> new IllegalArgumentException("AIR job not found: " + jobId);
    }
}
