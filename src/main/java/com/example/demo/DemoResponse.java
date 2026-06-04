package com.example.demo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DemoResponse {
    private String name;
    private String email;
    private String message;
    private String status;
    private String timestamp;
}

