package com.swiftlogistics.wms.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import jakarta.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Configuration class to load environment variables from .env file.
 * This loads environment variables at application startup to make them
 * available for Spring's property resolution.
 */
@Configuration
public class EnvironmentConfig {

    @PostConstruct
    public void loadDotenv() {
        try {
            // Try to load .env file from the project root
            Resource envFile = new FileSystemResource(".env");
            
            if (envFile.exists()) {
                loadEnvironmentFile(envFile);
            } else {
                System.out.println("Info: .env file not found, using existing environment variables");
            }
            
        } catch (Exception e) {
            // Log error but don't fail startup - environment variables might be set elsewhere
            System.err.println("Warning: Could not load .env file: " + e.getMessage());
        }
    }
    
    private void loadEnvironmentFile(Resource envFile) throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(envFile.getInputStream(), StandardCharsets.UTF_8))) {
            
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                
                // Skip empty lines and comments
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                
                // Parse key=value pairs
                int equalsIndex = line.indexOf('=');
                if (equalsIndex > 0) {
                    String key = line.substring(0, equalsIndex).trim();
                    String value = line.substring(equalsIndex + 1).trim();
                    
                    // Remove quotes if present
                    if (value.startsWith("\"") && value.endsWith("\"")) {
                        value = value.substring(1, value.length() - 1);
                    }
                    
                    // Only set if not already present (allows overriding via actual env vars)
                    if (System.getProperty(key) == null && System.getenv(key) == null) {
                        System.setProperty(key, value);
                    }
                }
            }
        }
    }
}
