package com.allobank.finance;
import com.allobank.finance.client.FrankfurterClient;
import com.allobank.finance.fetcher.LatestFetcher;
import com.allobank.finance.util.CalculatorUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class LatestFetcherTest {
    private FrankfurterClient client;
    private LatestFetcher fetcher;
    private final String githubUsername = "dinihanifia";

    @BeforeEach
    void setUp() {
        client = mock(FrankfurterClient.class);
        fetcher = new LatestFetcher(client);
    }

    @Test
    void testFetchLatestRates() {
        // Mock response dari API
        Map<String, Double> ratesMap = Map.of(
                "USD", 0.000059,
                "EUR", 0.00005
        );

        Map<String, Object> mockApiResponse = Map.of(
                "amount", 1.0,
                "base", "IDR",
                "date", "2026-02-20",
                "rates", ratesMap
        );

        // Stub method client
        when(client.getLatestRates()).thenReturn(mockApiResponse);

        // Panggil fetch
        Map<String, Object> result = (Map<String, Object>) fetcher.fetch();

        // Cek mapping rates
        List<Map<String, String>> rates = (List<Map<String, String>>) result.get("rates");
        assertThat(rates).hasSize(2);
        assertThat(rates).anyMatch(r -> r.get("code").equals("USD") && r.get("rate").equals("0.000059"));
        assertThat(rates).anyMatch(r -> r.get("code").equals("EUR") && r.get("rate").equals("0.000050"));

        // Hitung USD_BuySpread_IDR
        double spread = CalculatorUtil.count(githubUsername); // method statik
        double expectedUsdBuySpread = (1 / 0.000059) * (1 + spread);
        BigDecimal expected = BigDecimal.valueOf(expectedUsdBuySpread)
                .setScale(2, RoundingMode.HALF_DOWN);

        assertThat(result.get("USD_BuySpread_IDR")).isEqualTo(expected);
    }
}
