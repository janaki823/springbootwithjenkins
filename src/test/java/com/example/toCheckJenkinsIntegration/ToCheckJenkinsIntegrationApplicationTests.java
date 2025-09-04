package com.example.toCheckJenkinsIntegration;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ToCheckJenkinsIntegrationApplicationTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void contextLoads() {
        // Default test - checks if context starts
    }

    @Test
    void helloEndpointReturnsExpectedMessage() {
        // Call the "/" endpoint
        ResponseEntity<String> response = restTemplate.getForEntity("/", String.class);

        // Assert the response
        assertThat(response.getBody()).isEqualTo("Hello from Spring Boot + Jenkins!");
    }
}
