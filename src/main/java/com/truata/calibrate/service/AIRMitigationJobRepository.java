package com.truata.calibrate.service;

import com.truata.calibrate.data.AIRMitigationJob;

import java.util.Optional;

public interface AIRMitigationJobRepository {
    Optional<AIRMitigationJob> findById(String id);
}
