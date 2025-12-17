package me.urninax.cca2consumer.repositories;

import me.urninax.cca2consumer.plants.PlantImagePepper;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlantImagePepperRepository extends MongoRepository<PlantImagePepper, String> {
    Optional<PlantImagePepper> findById(int id);
}
