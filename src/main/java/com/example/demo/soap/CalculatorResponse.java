package com.example.demo.soap;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalculatorResponse {
    private double value;
    private String operation;
    private String timestamp;
}

