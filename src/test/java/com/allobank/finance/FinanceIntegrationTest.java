package com.allobank.finance;
import com.allobank.finance.service.InMemoryStore;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class FinanceIntegrationTest {
    @Autowired
    private InMemoryStore store;
    @Test
    @DisplayName("Load Data On Startup Test")
    void shouldLoadDataOnStartup() {
        Map<String, Object> data = store.getAll();

        assertNotNull(data);
        assertFalse(data.isEmpty());

        assertTrue(data.containsKey("latest_idr_rates"));
        assertTrue(data.containsKey("historical_idr_usd"));
        assertTrue(data.containsKey("supported_currencies"));
    }
}
