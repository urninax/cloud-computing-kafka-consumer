package me.urninax.cca2consumer.controllers;

import lombok.AllArgsConstructor;
import me.urninax.cca2consumer.repositories.PlantImageTomatoRepository;
import me.urninax.cca2consumer.responses.TotalResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/image-plant/tomato")
@AllArgsConstructor
public class TomatoController {
    private PlantImageTomatoRepository tomatoRepository;

    @GetMapping("/{imageId}")
    public ResponseEntity<?> getTomato(@PathVariable String imageId){
        return tomatoRepository.findById(imageId).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/total")
    public ResponseEntity<?> getTotalTomatoes(){
        return ResponseEntity.ok(new TotalResponse(tomatoRepository.count()));
    }
}
