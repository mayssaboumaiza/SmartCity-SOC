package org.example.apigateway.Config;

import io.netty.channel.ChannelOption;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;

import java.time.Duration;

@Configuration
public class CityInfoGraphQLConfig {

    @Value("${cityinfo.graphql.url:http://localhost:9080/graphql}")
    private String cityInfoGraphqlUrl;

    @Value("${cityinfo.graphql.timeout.connect:5000}")
    private int connectTimeout;

    @Value("${cityinfo.graphql.timeout.read:10000}")
    private int readTimeout;

    @Bean
    public WebClient cityInfoWebClient() {
        HttpClient httpClient = HttpClient.create()
                .responseTimeout(Duration.ofMillis(readTimeout))
                .tcpConfiguration(tcpClient ->
                        tcpClient.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, connectTimeout)
                );

        return WebClient.builder()
                .baseUrl(cityInfoGraphqlUrl) // pointe vers /graphql du service cityinfo
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .build();
    }

}
