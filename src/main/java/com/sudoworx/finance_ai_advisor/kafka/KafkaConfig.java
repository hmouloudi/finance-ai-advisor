package com.sudoworx.finance_ai_advisor.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    NewTopic minioEvents() {
        return TopicBuilder.name("minio-events")
            .partitions(1)
            .replicas(1)
            .build();
    }
}
