package com.allobank.finance.fetcher;
import com.allobank.finance.client.FrankfurterClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class HistoricalFetcher implements IDRDataFetcher{
    private final FrankfurterClient client;

    @Override
    public String getType() {
        return "historical_idr_usd";
    }

    @Override
    public Object fetch() {
        Map<String,Object> histories = (Map<String, Object>) client.getHistorical();
        Map<String, Map<String, Double>> obj = (Map<String, Map<String, Double>>) histories.get("rates");
        return obj.entrySet().stream()
                .map(entry ->
                        Map.of("date", entry.getKey(),
                        "usd_rate", String.format("%.6f", entry.getValue().get("USD"))
                ))
                .toList();
    }
}
