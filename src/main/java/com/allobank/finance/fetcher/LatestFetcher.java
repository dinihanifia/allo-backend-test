package com.allobank.finance.fetcher;
import com.allobank.finance.client.FrankfurterClient;
import com.allobank.finance.util.CalculatorUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

@Component
public class LatestFetcher implements IDRDataFetcher{
    public LatestFetcher(FrankfurterClient client) {
        this.client = client;
    }
    private final FrankfurterClient client;
    @Value("${github.username}")
    private String githubUsername;

    @Override
    public String getType() {
        return "latest_idr_rates";
    }

    @Override
    public Object fetch() {
        Map<String, Object> latest = (Map<String, Object>) client.getLatestRates();
        Map<String, Double> latestRates = (Map<String, Double>) latest.get("rates");
        var rates = latestRates.entrySet().stream()
                .map(entry -> Map.of(
                        "code", entry.getKey(),
                        "rate", String.format("%.6f", entry.getValue())
                ))
                .toList();

        Double getUsdRate = latestRates.get("USD");
        Double countUsername = CalculatorUtil.count(githubUsername);
        BigDecimal usdBuySpread = BigDecimal.valueOf((1 / getUsdRate) * (1 + countUsername));

        latest.put("rates", rates);
        latest.put("USD_BuySpread_IDR", usdBuySpread.setScale(2, RoundingMode.HALF_DOWN));
        return latest;
    }
}