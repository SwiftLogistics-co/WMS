package com.swiftlogistics.wms;

import com.swiftlogistics.wms.config.TestBeansConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@ActiveProfiles("test")
@Import(TestBeansConfig.class)
@TestPropertySource(properties = {
    "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration,org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration",
    "spring.kafka.enabled=false",
    "spring.redis.enabled=false",
    "wms.kafka.enabled=false",
    "wms.legacy.enabled=false"
})
public class SimpleContextTest {

    @Test
    public void contextLoads() {
        // This test will pass if the application context loads successfully
    }
}
