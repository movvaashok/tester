package com.truata.calibrate.service;

import com.truata.calibrate.data.DataAsset;

import java.util.stream.Stream;

public interface DataAssetRepository {
    Stream<DataAsset> findByProfileName(String profileName, String tenantId);
}
