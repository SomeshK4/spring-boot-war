package com.example.demo.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@WebService(
        serviceName = "CalculatorService",
        portName = "CalculatorPort",
        targetNamespace = "http://example.com/demo/soap"
)
public class CalculatorWebService {

    @WebMethod(operationName = "add")
    @WebResult(name = "result")
    public CalculatorResponse add(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        log.info("Invoked {}.{} with a={}, b={}", this.getClass().getSimpleName(), "add", a, b);
        return new CalculatorResponse(a + b, "add", LocalDateTime.now().toString());
    }

    @WebMethod(operationName = "subtract")
    @WebResult(name = "result")
    public CalculatorResponse subtract(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        log.info("Invoked {}.{} with a={}, b={}", this.getClass().getSimpleName(), "subtract", a, b);
        return new CalculatorResponse(a - b, "subtract", LocalDateTime.now().toString());
    }

    @WebMethod(operationName = "multiply")
    @WebResult(name = "result")
    public CalculatorResponse multiply(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        log.info("Invoked {}.{} with a={}, b={}", this.getClass().getSimpleName(), "multiply", a, b);
        return new CalculatorResponse(a * b, "multiply", LocalDateTime.now().toString());
    }

    @WebMethod(operationName = "divide")
    @WebResult(name = "result")
    public CalculatorResponse divide(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        log.info("Invoked {}.{} with a={}, b={}", this.getClass().getSimpleName(), "divide", a, b);
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return new CalculatorResponse(a / b, "divide", LocalDateTime.now().toString());
    }
}

