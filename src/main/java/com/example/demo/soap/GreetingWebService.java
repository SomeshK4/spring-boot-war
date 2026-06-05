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
        serviceName = "GreetingService",
        portName = "GreetingPort",
        targetNamespace = "http://example.com/demo/soap"
)
public class GreetingWebService {

    @WebMethod(operationName = "getGreeting")
    @WebResult(name = "greetingResponse")
    public GreetingResponse getGreeting(@WebParam(name = "name") String name) {
        log.info("Invoked {}.{} with name: {}", this.getClass().getSimpleName(), "getGreeting", name);
        return new GreetingResponse("Hello, " + name + "!", LocalDateTime.now().toString());
    }
}

