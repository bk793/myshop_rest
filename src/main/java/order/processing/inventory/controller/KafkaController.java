package order.processing.inventory.controller;

import order.processing.inventory.kafka.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/publish")
public class KafkaController {
    @Autowired
    private KafkaProducerService kafkaProducerService;

    @PostMapping("/{message}")
    public String publishMessage(@PathVariable String message) {
        kafkaProducerService.sendMessage(message);
        return "Message sent: " + message;
    }
}


