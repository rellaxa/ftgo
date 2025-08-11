package ru.ftgo.kitchen.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import ru.ftgo.kitchen.domain.Order;

@Slf4j
@Service
public class KitchenService {

	@KafkaListener(topics = "job4j_orders")
	public void receiveOrder(ConsumerRecord<String, Order> orderRecord) {
		log.debug("Received topic: {}", orderRecord.topic());
		log.debug("Received key: {}", orderRecord.key());
		log.debug("Received order: {}", orderRecord.value().toString());
		log.debug("Received partition: {}", orderRecord.partition());
	}
}
