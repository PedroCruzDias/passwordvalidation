package com.example.passwordvalidator.integration;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PasswordControllerIT {

    @LocalServerPort
    private int port;

    @Autowired
    private RestTemplate restTemplate;

    private String url() {
        return "http://localhost:" + port + "/api/password/validate";
    }

    @Test
    @DisplayName("Deve retornar true quando a senha for válida")
    void shouldReturnTrueForValidPassword() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> request =
                new HttpEntity<>("\"AbTp9!fok\"", headers);

        ResponseEntity<Boolean> response =
                restTemplate.exchange(
                        url(),
                        HttpMethod.POST,
                        request,
                        Boolean.class
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isTrue();
    }

    @Test
    @DisplayName("Deve retornar false quando a senha for inválida")
    void shouldReturnFalseForInvalidPassword() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> request =
                new HttpEntity<>("\"aa\"", headers);

        ResponseEntity<Boolean> response =
                restTemplate.exchange(
                        url(),
                        HttpMethod.POST,
                        request,
                        Boolean.class
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isFalse();
    }

    @Configuration
    static class TestConfig {
        @Bean
        RestTemplate restTemplate() {
            return new RestTemplate();
        }
    }
}
