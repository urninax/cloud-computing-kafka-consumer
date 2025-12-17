package me.urninax.cca2consumer.controllers;

import lombok.AllArgsConstructor;
import me.urninax.cca2consumer.repositories.PlantImagePotatoRepository;
import me.urninax.cca2consumer.responses.TotalResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/image-plant/potato")
@AllArgsConstructor
public class PotatoController {
    private PlantImagePotatoRepository potatoRepository;

    @GetMapping("/{imageId}")
    public ResponseEntity<?> getPotato(@PathVariable Integer imageId){
        return potatoRepository.findById(imageId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/total")
    public ResponseEntity<?> getTotalPotatoes(){
        return ResponseEntity.ok(new TotalResponse(potatoRepository.count()));
    }
}
