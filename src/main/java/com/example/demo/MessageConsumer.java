package com.example.demo;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.io.FileWriter;
import java.io.IOException;

@Component
public class MessageConsumer {

    @KafkaListener(topics = "quickstart-events")
    public void processMessage(String content) {
        // Ausgabe auf der Konsole
        System.out.println("Read from Message Queue: " + content);

        // Logging in Datei "warehouse.log"
        try (FileWriter fw = new FileWriter("warehouse.log", true)) {
            fw.write(content + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
