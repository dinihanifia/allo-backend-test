package com.allobank.finance.fetcher;
import com.allobank.finance.client.FrankfurterClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class CurrencyFetcher implements IDRDataFetcher{
    private final FrankfurterClient client;

    @Override
    public String getType() {
        return "supported_currencies";
    }

    @Override
    public Object fetch() {
        Map<String, String> currencies = (Map<String, String>) client.getCurrencies();;
        return currencies.entrySet().stream()
                .map(entry -> Map.of(
                        "code", entry.getKey(),
                        "name", entry.getValue()
                ))
                .toList();
    }
}