package com.pyramix.kafka.consumer.config.error;

import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.listener.CommonErrorHandler;
import org.springframework.kafka.listener.MessageListenerContainer;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class KafkaErrorHandler implements CommonErrorHandler {

	@Override
	public boolean handleOne(Exception thrownException, ConsumerRecord<?, ?> record, Consumer<?, ?> consumer,
			MessageListenerContainer container) {
		return CommonErrorHandler.super.handleOne(thrownException, record, consumer, container);
	}

	@Override
	public void handleOtherException(Exception thrownException, Consumer<?, ?> consumer,
			MessageListenerContainer container, boolean batchListener) {
		// CommonErrorHandler.super.handleOtherException(thrownException, consumer, container, batchListener);
		handle(thrownException, consumer);
	}

	private void handle(Exception exception, Consumer<?,?> consumer) {
		log.error("Exception thrown", exception);
	}
}
