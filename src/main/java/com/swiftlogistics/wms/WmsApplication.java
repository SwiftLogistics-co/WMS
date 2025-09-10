package com.swiftlogistics.wms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.oauth2.resource.servlet.OAuth2ResourceServerAutoConfiguration;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Main application class for the WMS Adapter Service.
 * This service acts as a bridge between the SwiftTrack platform and warehouse systems,
 * handling package-related events and state changes.
 */
@SpringBootApplication(
        exclude = {
                SecurityAutoConfiguration.class,                  // disable Spring Security
                OAuth2ResourceServerAutoConfiguration.class       // disable JWT resource server
        }
)
@EnableRetry
@EnableAsync
@EnableScheduling
public class WmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(WmsApplication.class, args);
    }
}
