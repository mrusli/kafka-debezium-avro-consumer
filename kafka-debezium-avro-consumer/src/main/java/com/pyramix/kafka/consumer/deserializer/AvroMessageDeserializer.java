package com.pyramix.kafka.consumer.deserializer;

import java.util.Map;

import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.header.Headers;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.apicurio.registry.serde.avro.AvroKafkaDeserializer;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AvroMessageDeserializer extends AvroKafkaDeserializer<Object> {
	private ObjectMapper objectMapper = new ObjectMapper();
	
	public AvroMessageDeserializer() {
		super();
		log.info("AvroMessageDeserializer created");
	}

	@Override
	public Object deserialize(String topic, Headers headers, byte[] data) {
		try {
			if (data == null) {
				log.info("Null received at deserializating");
				return null;
			}
			log.info("Deserializing...");
			return objectMapper.readValue(new String(data, "UTF-8"), Object.class);
		} catch (Exception e) {
			throw new SerializationException("Error when deserializaing byte[]");
		}
		
	}

	@Override
	public void configure(Map<String, ?> configs, boolean isKey) {
		// TODO Auto-generated method stub
		// super.configure(configs, isKey);
	}

	@Override
	public void close() {
		// TODO Auto-generated method stub
		// super.close();
	}

}
