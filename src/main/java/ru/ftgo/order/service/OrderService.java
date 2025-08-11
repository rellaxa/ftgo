package ru.ftgo.order.service;

import lombok.AllArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.ftgo.order.domain.Order;

import java.util.concurrent.atomic.AtomicLong;

@Service
@AllArgsConstructor
public class OrderService {

	private final KafkaTemplate<String, Order> kafkaTemplate;

	private final AtomicLong counter = new AtomicLong(0);

	public Order save(Order order) {
		// TODO DB persist
		order.setId(counter.getAndIncrement());
		kafkaTemplate.send("job4j_orders", order);
		return order;
	}
}
