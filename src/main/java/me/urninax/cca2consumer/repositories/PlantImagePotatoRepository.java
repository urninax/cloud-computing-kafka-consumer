package me.urninax.cca2consumer.repositories;

import me.urninax.cca2consumer.plants.PlantImagePotato;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlantImagePotatoRepository extends MongoRepository<PlantImagePotato, String> {
    Optional<PlantImagePotato> findById(int id);
}
