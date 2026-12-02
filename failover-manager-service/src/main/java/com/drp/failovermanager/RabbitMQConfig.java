package com.drp.failovermanager;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.amqp.rabbit.listener.adapter.MessageListenerAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RabbitMQConfig {

    @Bean
    public Queue incidentEventQueue() {
        return new Queue("incident-event-queue", true);
    }

    @Bean
    public TopicExchange incidentEventExchange() {
        return new TopicExchange("incident-event-exchange");
    }

    @Bean
    public Binding incidentEventBinding(Queue incidentEventQueue, TopicExchange incidentEventExchange) {
        return BindingBuilder.bind(incidentEventQueue).to(incidentEventExchange).with("incident.event.type");
    }

    @Bean
    public Queue recoveryNotificationQueue() {
        return new Queue("recovery-notification-queue", true);
    }

    @Bean
    public TopicExchange recoveryNotificationExchange() {
        return new TopicExchange("recovery-notification-exchange");
    }

    @Bean
    public Binding recoveryNotificationBinding(Queue recoveryNotificationQueue, TopicExchange recoveryNotificationExchange) {
        return BindingBuilder.bind(recoveryNotificationQueue).to(recoveryNotificationExchange).with("recovery.notification.type");
    }

    @Bean
    public SimpleMessageListenerContainer container(ConnectionFactory connectionFactory,
                                                     MessageListenerAdapter listenerAdapter) {
        SimpleMessageListenerContainer container = new SimpleMessageListenerContainer();
        container.setConnectionFactory(connectionFactory);
        container.setQueueNames("incident-event-queue");
        container.setMessageListener(listenerAdapter);
        return container;
    }

    @Bean
    public MessageListenerAdapter listenerAdapter(IncidentEventReceiver receiver) {
        return new MessageListenerAdapter(receiver, "receiveMessage");
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
