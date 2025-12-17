package me.urninax.cca2consumer.responses;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TotalResponse(
        @JsonProperty("total_images")
        long totalImages
) {
}
