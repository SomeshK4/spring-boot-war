package com.example.demo;

import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * @author Somesh Kumar
 */
@Slf4j
@RestController
@RequestMapping("/demo")
@RequiredArgsConstructor
public class DemoController {

    /** Encrypted value from application.properties (no {cipher} prefix). */
    @Value("${app.secret.password.encrypted}")
    private String encryptedSecret;

    /** Provided by {@link com.example.config.CryptoConfig}. */
    private final TextEncryptor textEncryptor;

    /** Decrypted once at startup and cached. */
    private String secretPassword;

    @PostConstruct
    void init() {
        this.secretPassword = textEncryptor.decrypt(encryptedSecret);
    }

    @GetMapping
    public String hello() {
        log.info("Invoked {}.{}", this.getClass().getSimpleName(), "hello");
        return "Hello, World!";
    }

    @GetMapping(value = "/secret", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> secret() {
        log.info("Invoked {}.{} - returning decrypted secret",
                this.getClass().getSimpleName(), "secret");
        return Map.of("password", secretPassword);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public DemoResponse createDemo(@Valid @RequestBody DemoRequest request) {
        log.info("Invoked {}.{} with request: {}", this.getClass().getSimpleName(), "createDemo", request);
        return DemoResponse.builder()
                .name(request.getName())
                .email(request.getEmail())
                .message(request.getMessage())
                .status("SUCCESS")
                .timestamp(LocalDateTime.now().toString())
                .build();
    }

}
