package me.urninax.cca2consumer.plants;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.List;

@Document("imagecolplantpepper")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PlantImagePepper {
    @Id
    @JsonIgnore
    private String mongoId;
    private int id;

    @Field("camera_id")
    @JsonProperty("camera_id")
    private int cameraId;
    private byte[] data;

    @Field("gps_coordinates")
    @JsonProperty("gps_coordinates")
    private List<Double> gpsCoordinates;
    private String disease;
    private Double percentage;

    @Field("created_at")
    @JsonProperty("created_at")
    private LocalDateTime createdAt;

    @Field("updated_at")
    @JsonProperty("updated_at")
    private LocalDateTime updatedAt;

    @Field("is_active")
    @JsonProperty("is_active")
    private boolean active;

    @Field("is_deleted")
    @JsonProperty("is_deleted")
    private boolean deleted;
}
