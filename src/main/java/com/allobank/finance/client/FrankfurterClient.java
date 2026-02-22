package com.allobank.finance.client;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;
@RequiredArgsConstructor
public class FrankfurterClient {
    private final WebClient webClient;
    private static final Logger log = LoggerFactory.getLogger(FrankfurterClient.class);
    public Object getLatestRates() {
        log.info("===================== Getting latest rates =====================");
        return webClient.get()
                .uri("/latest?base=IDR")
                .retrieve()
                .bodyToMono(Object.class)
                .block();
    }

    public Object getHistorical() {
        log.info("===================== Getting historical =====================");
        return webClient.get()
                .uri("/2024-01-01..2024-01-05?from=IDR&to=USD")
                .retrieve()
                .bodyToMono(Object.class)
                .block();
    }

    public Object getCurrencies() {
        log.info("===================== Getting currencies =====================");
        return webClient.get()
                .uri("/currencies")
                .retrieve()
                .bodyToMono(Object.class)
                .block();
    }
}
