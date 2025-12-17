package me.urninax.cca2consumer;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.urninax.cca2consumer.events.Event;
import me.urninax.cca2consumer.services.UpsertService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@AllArgsConstructor
@Slf4j
public class TopicsListener {
    private ObjectMapper objectMapper;
    private UpsertService upsertService;

    @KafkaListener(
            topics = {"potato"}
    )
    public void consumePotato(String message, Acknowledgment ack){
        try{
            Event potatoEvent = objectMapper.readValue(message, Event.class);
            upsertService.upsertFromEvent(potatoEvent, LeafType.POTATO);

            log.info("Potato consumed: {}", potatoEvent.id());

            ack.acknowledge();
        }catch (Exception e){
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }

    @KafkaListener(topics = {"pepper"})
    public void consumePepper(String message, Acknowledgment ack){
        try{
            Event pepperEvent = objectMapper.readValue(message, Event.class);
            upsertService.upsertFromEvent(pepperEvent, LeafType.PEPPER);

            log.info("Pepper consumed: {}", pepperEvent.id());

            ack.acknowledge();
        }catch(Exception e){
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }

    @KafkaListener(topics = {"tomato"})
    public void consumeTomato(String message, Acknowledgment ack){
        try{
            Event tomato = objectMapper.readValue(message, Event.class);
            upsertService.upsertFromEvent(tomato, LeafType.TOMATO);

            log.info("Tomato consumed: {}", tomato.id());

            ack.acknowledge();
        }catch(Exception e){
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}
