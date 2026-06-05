package com.example.demo;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * @author Somesh Kumar
 */
@Slf4j
@RestController
@RequestMapping("/demo")
public class DemoController {

    @Value("${db.password}")
    private String dbPassword;

    @GetMapping
    public String hello() {
        log.info("Invoked {}.{}", this.getClass().getSimpleName(), "hello");
        log.info("dbPassword: {}", dbPassword);
        return "Hello, World!";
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
