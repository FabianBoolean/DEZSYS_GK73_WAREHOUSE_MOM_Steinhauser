package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class KafkaSender {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @GetMapping("/sendWarehouseData")
    public String sendWarehouseData() {
        try {
            // JSON vom Warehouse REST-Service abrufen
            RestTemplate restTemplate = new RestTemplate();
            String url = "http://localhost:8081/warehouse/001/json";
            String json = restTemplate.getForObject(url, String.class);

            // An Kafka senden
            kafkaTemplate.send("quickstart-events", json);

            return "Warehouse data sent: " + json;
        } catch (Exception e) {
            e.printStackTrace();
            return "Error sending warehouse data";
        }
    }
}