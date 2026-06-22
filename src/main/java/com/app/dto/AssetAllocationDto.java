package com.app.dto;

import com.app.enums.Status;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record AssetAllocationDto(
        @NotNull
        String remarks
) {
}
