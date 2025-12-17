package me.urninax.cca2consumer.repositories;

import me.urninax.cca2consumer.plants.PlantImageTomato;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlantImageTomatoRepository extends MongoRepository<PlantImageTomato, String> {
    Optional<PlantImageTomato> findById(int id);
}
