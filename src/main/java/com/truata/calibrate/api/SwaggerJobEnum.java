package com.truata.calibrate.api;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum SwaggerJobEnum {

    FINGERPRINTJOB("FingerprintJob"),
    IDENTIFYJOB("IdentifyJob"),
    TRANSFORMJOB("TransformJob"),
    AIRJOB("AIRJob"),
    AIRMITGATIONJOB("AIRMitigationJob");

    private String value;

    SwaggerJobEnum(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return this.value;
    }

    @Override
    public String toString() {
        return String.valueOf(this.value);
    }

    @JsonCreator
    public static SwaggerJobEnum fromValue(String value) {
        for (SwaggerJobEnum b : SwaggerJobEnum.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unknown value: " + value);
    }
}
