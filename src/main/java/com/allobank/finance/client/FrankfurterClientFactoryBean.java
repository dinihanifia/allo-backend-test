package com.allobank.finance.client;
import com.allobank.finance.config.FrankfurterProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;
import java.time.Duration;

@Configuration
@RequiredArgsConstructor
public class FrankfurterClientFactoryBean implements FactoryBean<FrankfurterClient> {
    private final FrankfurterProperties frankfurterProperties;
    @Override
    public FrankfurterClient getObject() throws Exception {
        ConnectionProvider provider = ConnectionProvider.create("frankfurter-conn");
        HttpClient httpClient = HttpClient.create(provider)
                .responseTimeout(Duration.ofMillis(frankfurterProperties.getTimeoutMs()));
        var webClient = WebClient.builder()
                .baseUrl(frankfurterProperties.getBaseUrl())
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .build();
        return new FrankfurterClient(webClient);
    }

    @Override
    public Class<?> getObjectType() {
        return FrankfurterClient.class;
    }

    @Override
    public boolean isSingleton() {
        return Boolean.TRUE;
    }
}
