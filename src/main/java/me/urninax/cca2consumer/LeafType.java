package me.urninax.cca2consumer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import me.urninax.cca2consumer.plants.PlantImagePepper;
import me.urninax.cca2consumer.plants.PlantImagePotato;
import me.urninax.cca2consumer.plants.PlantImageTomato;

@Getter
@AllArgsConstructor
public enum LeafType {
    POTATO(PlantImagePotato.class), TOMATO(PlantImageTomato.class), PEPPER(PlantImagePepper.class);

    private final Class<?> leafClass;
}
