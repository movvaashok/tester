package com.truata.calibrate.service;

import com.truata.calibrate.api.SwaggerDataAssetMitigationSummary;
import com.truata.calibrate.api.SwaggerDataAssetRiskAssessmentSummary;
import com.truata.calibrate.data.AIRJob;
import com.truata.calibrate.data.AIRMitigationJob;
import com.truata.calibrate.data.DataAsset;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Stream;

import static org.springframework.util.StringUtils.isEmpty;

@Service
public class DataAssetService {

    private static final Logger log = LoggerFactory.getLogger(DataAssetService.class);

    private final AIRJobService airJobService;
    private final CurrentUser currentUser;
    private final DataAssetRepository assets;
    private final AIRMitigationJobRepository airMitigationJobRepository;

    public DataAssetService(AIRJobService airJobService,
                            CurrentUser currentUser,
                            DataAssetRepository assets,
                            AIRMitigationJobRepository airMitigationJobRepository) {
        this.airJobService = airJobService;
        this.currentUser = currentUser;
        this.assets = assets;
        this.airMitigationJobRepository = airMitigationJobRepository;
    }

    /**
     * Returns risk assessment summaries for all data assets under the given profile.
     *
     * Each summary includes a `status` field fetched from the AIRJob associated
     * with the parent asset's lastAIRJobId. Mitigation child assets also have
     * their AIR mitigation job status populated.
     *
     * Why sequential (not async):
     *   - CurrentUser.getTenantId() is request-scoped (ThreadLocal). Async threads
     *     lose this context, causing NullPointerExceptions or wrong-tenant lookups.
     *   - A profile typically has a small number of data assets; the sequential
     *     overhead is negligible.
     *   - If scale requires async, capture tenantId before the async boundary and
     *     pass it explicitly, or use Spring's DelegatingSecurityContextExecutor.
     */
    public List<SwaggerDataAssetRiskAssessmentSummary> findRiskAssessmentDataAssetSummaries(String profileName) {
        Map<DataAsset, List<DataAsset>> parentAndMitigatedAssets = new HashMap<>();
        Map<String, DataAsset> parentAssetsById = new HashMap<>();

        assets.findByProfileName(profileName, currentUser.getTenantId())
            .sorted(Comparator.comparing(DataAsset::getMitigationParentId,
                Comparator.nullsFirst(Comparator.naturalOrder())))
            .forEach(a -> {
                if (isEmpty(a.getMitigationParentId())) {
                    parentAndMitigatedAssets.putIfAbsent(a, new ArrayList<>());
                    parentAssetsById.put(a.getId(), a);
                } else {
                    parentAndMitigatedAssets.computeIfPresent(
                        parentAssetsById.get(a.getMitigationParentId()),
                        (DataAsset k, List<DataAsset> v) -> {
                            v.add(a);
                            return v;
                        });
                }
            });

        return parentAndMitigatedAssets.entrySet().stream()
            .map(e -> buildRiskAssessmentSummary(e.getKey(), e.getValue()))
            .sorted(Comparator.comparing(SwaggerDataAssetRiskAssessmentSummary::getCreated).reversed())
            .toList();
    }

    /**
     * Builds the summary for a parent asset and its mitigated children.
     * Populates `status` from the AIRJob if the asset has a lastAIRJobId.
     */
    private SwaggerDataAssetRiskAssessmentSummary buildRiskAssessmentSummary(
            DataAsset parentAsset, List<DataAsset> mitigatedAssets) {

        var summary = parentAsset.toSwaggerRiskAssessmentSummary();

        if (parentAsset.getLastAIRJobId() != null) {
            try {
                AIRJob airJob = airJobService.getAIRJob(parentAsset.getLastAIRJobId());
                summary.status(airJob.getStatus());
            } catch (Exception ex) {
                log.warn("Failed to get AIR job status for asset {}: {}",
                    parentAsset.getId(), ex.getMessage());
            }
        }

        List<SwaggerDataAssetMitigationSummary> mitigationSummaries = mitigatedAssets.stream()
            .map(this::buildMitigationSummary)
            .sorted(Comparator.comparing(SwaggerDataAssetMitigationSummary::getCreated).reversed())
            .toList();

        summary.mitigatedDataAssetSummaries(mitigationSummaries);
        return summary;
    }

    /**
     * Builds the mitigation summary for a child asset.
     * Populates airJobStatus from the AIRMitigationJob if available.
     */
    private SwaggerDataAssetMitigationSummary buildMitigationSummary(DataAsset mitigatedAsset) {
        var mitigationSummary = mitigatedAsset.toSwaggerMitigationSummary();

        if (mitigatedAsset.getLastAIRJobId() != null) {
            try {
                AIRMitigationJob mitigationJob = airMitigationJobRepository
                    .findById(mitigatedAsset.getLastAIRJobId())
                    .orElse(null);
                if (mitigationJob != null) {
                    mitigationSummary.setAirJobStatus(mitigationJob.getStatus());
                }
            } catch (Exception ex) {
                log.warn("Failed to get mitigation job status for asset {}: {}",
                    mitigatedAsset.getId(), ex.getMessage());
            }
        }

        return mitigationSummary;
    }
}
