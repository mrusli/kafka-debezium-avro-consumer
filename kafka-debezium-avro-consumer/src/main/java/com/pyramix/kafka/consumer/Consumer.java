package com.pyramix.kafka.consumer;

import org.apache.avro.generic.GenericRecord;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class Consumer {
	
	public Consumer() {
		super();
		log.info("Kafka Consumer created");
	}

	@KafkaListener(topics = "mysql_topic.e050_pyramix_schema.inventory_code", groupId = "group-01", properties = {
			ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG + "=io.apicurio.registry.serde.avro.AvroKafkaDeserializer",
			ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG + "=io.apicurio.registry.serde.avro.AvroKafkaDeserializer" 
			// "=com.pyramix.kafka.consumer.deserializer.AvroMessageDeserializer"
			// "=io.apicurio.registry.serde.avro.AvroKafkaDeserializer"
			})
	public void listen(GenericRecord message) {		
		log.info("Received Message: {}", message.toString());
	}
}
