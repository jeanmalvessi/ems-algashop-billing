package com.algaworks.algashop.billing.infrastructure.kafka;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@Validated
@Data
@ConfigurationProperties("algashop.messaging.kafka")
public class AlgaShopMessagingKafkaProperties {

    @Deprecated
    private String orderEventTopicName;

    @NotBlank
    private String invoiceEventTopicName;

    @Deprecated
    private String orderEventsConsumerGroup;

    @NotBlank
    private String invoiceEventsConsumerGroup;

    @Deprecated
    private String stockEventTopicName;

    @Deprecated
    private String stockEventsConsumerGroup;
    
    @NotBlank
    private String invoiceCommandsTopicName;

    @NotBlank
    private String invoiceCommandsConsumerGroup;
}
