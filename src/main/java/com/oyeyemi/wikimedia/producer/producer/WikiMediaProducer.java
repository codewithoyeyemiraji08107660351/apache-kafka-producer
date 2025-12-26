package com.oyeyemi.wikimedia.producer.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class WikiMediaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void publishMessage(String msg){
        log.info(String.format("Sending message to wikimedia-stream topic: %s", msg));
        kafkaTemplate.send("wikimedia-stream", msg);
    }
}
