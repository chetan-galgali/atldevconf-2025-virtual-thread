package com.home.sbvirtualthread.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.concurrent.Executors;

@Configuration
public class HttpClientConfig {

    /**
     * Configure a custom RestClient.Builder with optimized HTTP client settings
     * This helps prevent "too many concurrent streams" errors when using virtual threads
     */
    @Bean
    public RestClient.Builder restClientBuilder() {
        // Create HTTP client with HTTP/1.1 to avoid concurrent streams issues
        HttpClient httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1) // Use HTTP/1.1 to avoid concurrent streams limit
                .connectTimeout(Duration.ofSeconds(30))
                .executor(Executors.newVirtualThreadPerTaskExecutor()) // Use virtual threads for HTTP client
                .build();

        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
        requestFactory.setReadTimeout(Duration.ofSeconds(60));

        return RestClient.builder()
                .requestFactory(requestFactory);
    }

    /**
     * Create JsonPlaceholder HTTP Exchange client using the configured RestClient
     */
    @Bean
    public JsonPlaceholderClient jsonPlaceholderClient() {
		RestClient restClient = RestClient.create("https://jsonplaceholder.typicode.com");
        
        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
        
        return factory.createClient(JsonPlaceholderClient.class);
    }
}