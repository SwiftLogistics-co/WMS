package com.swiftlogistics.wms.config;

import com.swiftlogistics.wms.service.KafkaProducerService;
import com.swiftlogistics.wms.service.WmsTcpClientService;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.kafka.core.KafkaTemplate;

@TestConfiguration
public class TestBeansConfig {

    @Bean
    @Primary
    public KafkaTemplate<String, Object> kafkaTemplate() {
        return Mockito.mock(KafkaTemplate.class);
    }

    @Bean
    @Primary
    public RedisTemplate<String, Object> redisTemplate() {
        return Mockito.mock(RedisTemplate.class);
    }

    @Bean
    @Primary
    public KafkaProducerService kafkaProducerService() {
        return Mockito.mock(KafkaProducerService.class);
    }

    @Bean
    @Primary
    public WmsTcpClientService wmsTcpClientService() {
        return Mockito.mock(WmsTcpClientService.class);
    }
}