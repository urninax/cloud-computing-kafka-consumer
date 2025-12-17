package me.urninax.cca2consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

@SpringBootApplication
public class Cca2consumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(Cca2consumerApplication.class, args);
    }

    @Bean
    public ObjectMapper objectMapper(){
        return JsonMapper.builder()
                .findAndAddModules().build();
    }

}
