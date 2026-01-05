package com.pyramix.kafka.consumer.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.CommonErrorHandler;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;

import com.pyramix.kafka.consumer.config.error.KafkaErrorHandler;

// import com.pyramix.kafka.consumer.deserializer.AvroMessageDeserializer;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
@EnableKafka
public class KafkaConsumerConfig {
	@Bean
	ConsumerFactory<String, String> consumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(io.apicurio.registry.serde.avro.AvroSerdeConfig.REGISTRY_URL, "http://localhost:8080/apis/registry/v2");
        		// io.apicurio.registry.serde.SerdeConfig.REGISTRY_URL, "http://localhost:8080/apis/registry/v2");
        		// io.apicurio.registry.serde.SerdeConfig.ENABLE_HEADERS, "false");
        	// "apicurio.registry.url"
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "group-01");
        // props.put("spring.kafka.consumer.enable-auto-commit", Boolean.TRUE);
        		// ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, "true");
        // props.put(ConsumerConfig.AUTO_COMMIT_INTERVAL_MS_CONFIG, "1000");
        // props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, org.apache.kafka.common.serialization.StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, org.apache.kafka.common.serialization.StringDeserializer.class);
        		// io.apicurio.registry.serde.avro.AvroKafkaDeserializer.class);
        // props.put(io.apicurio.registry.serde.avro.AvroSerdeConfig.USE_SPECIFIC_AVRO_READER, Boolean.TRUE);
        // props.put(io.apicurio.registry.serde.avro.AvroSerdeConfig.AVRO_DATUM_PROVIDER, "io.apicurio.registry.serde.avro.ReflectAvroDatumProvider");
        // props.put(SerdeConfig.FIND_LATEST_ARTIFACT, Boolean.TRUE);
        
        return new DefaultKafkaConsumerFactory<>(props);
    } 
	
    @Bean
    ConcurrentKafkaListenerContainerFactory<String, String> kafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, String> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory());
        return factory;
    }

}
