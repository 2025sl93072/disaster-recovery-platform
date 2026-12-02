package com.drp.recoveryaction;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
}
