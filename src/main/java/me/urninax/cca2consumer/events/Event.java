package me.urninax.cca2consumer.events;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

public record Event(
        int id,

        @JsonProperty("camera_id")
        int cameraId,
        String data,

        @JsonProperty("gps_coordinates")
        List<Double> gps,
        String disease,
        Double percentage,

        @JsonProperty("created_at")
        LocalDateTime createdAt,

        @JsonProperty("updated_at")
        LocalDateTime updatedAt,

        @JsonProperty("is_active")
        boolean isActive,

        @JsonProperty("is_deleted")
        boolean isDeleted
) {
}
