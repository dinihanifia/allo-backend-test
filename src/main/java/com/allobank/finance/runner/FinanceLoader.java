package com.allobank.finance.runner;
import com.allobank.finance.fetcher.IDRDataFetcher;
import com.allobank.finance.service.InMemoryStore;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class FinanceLoader implements ApplicationRunner {
    private final List<IDRDataFetcher> fetchers;
    private final InMemoryStore store;
    private static final Logger log = LoggerFactory.getLogger(FinanceLoader.class);
    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.info("===================== Starting Finance Loader ===================== ");
        Map<String, Object> data = new LinkedHashMap<>();
        for (IDRDataFetcher fetcher : fetchers) {
            data.put(fetcher.getType(), fetcher.fetch());
        }
        store.init(data);
        log.info("===================== Ending Finance Loader ==================== ");
    }
}