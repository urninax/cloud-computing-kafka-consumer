package me.urninax.cca2consumer.services;

import me.urninax.cca2consumer.LeafType;
import me.urninax.cca2consumer.events.Event;
import me.urninax.cca2consumer.plants.PlantImagePotato;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

import java.util.Base64;

@Component
public class UpsertService {
    private final MongoTemplate mongoTemplate;

    public UpsertService(MongoTemplate mongoTemplate){
        this.mongoTemplate = mongoTemplate;
    }

    public void upsertFromEvent(Event e, LeafType type){
        Query query = new Query(Criteria.where("id").is(e.id()));

        Update update = new Update()
                .set("camera_id", e.cameraId())
                .set("gps_coordinates", e.gps())
                .set("disease", e.disease())
                .set("percentage", e.percentage())
                .set("is_active", e.isActive())
                .set("is_deleted", e.isDeleted())
                .set("updated_at", e.updatedAt());

        if (e.data() != null && !e.data().isBlank()) {
            byte[] imageBytes = Base64.getDecoder().decode(e.data());
            update.set("data", imageBytes);
            update.setOnInsert("created_at", e.createdAt());
        }

        mongoTemplate.upsert(query, update, type.getLeafClass());
    }
}
