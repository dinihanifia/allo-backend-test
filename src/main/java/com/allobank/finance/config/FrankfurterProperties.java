package com.allobank.finance.config;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "frankfurter")
@Data
public class FrankfurterProperties {
    String baseUrl;
    Long timeoutMs=5000L;
}
