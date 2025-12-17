package me.urninax.cca2consumer.controllers;

import lombok.AllArgsConstructor;
import me.urninax.cca2consumer.repositories.PlantImagePepperRepository;
import me.urninax.cca2consumer.responses.TotalResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/image-plant/pepper")
@AllArgsConstructor
public class PepperController {
    private PlantImagePepperRepository pepperRepository;

    @GetMapping("/{imageId}")
    public ResponseEntity<?> getPepper(@PathVariable String imageId){
        return pepperRepository.findById(imageId).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/total")
    public ResponseEntity<?> getTotalPepper(){
        return ResponseEntity.ok(new TotalResponse(pepperRepository.count()));
    }
}
