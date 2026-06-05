package com.example.demo.soap;

import jakarta.annotation.PostConstruct;
import jakarta.jws.WebService;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class CxfConfig {

    private final Bus bus;
    private final ApplicationContext context;

    public CxfConfig(Bus bus, ApplicationContext context) {
        this.bus = bus;
        this.context = context;
    }

    @PostConstruct
    public void publishAllServices() {
        Map<String, Object> beans = context.getBeansWithAnnotation(WebService.class);
        beans.values().forEach(bean -> {
            WebService ws = bean.getClass().getAnnotation(WebService.class);
            new EndpointImpl(bus, bean).publish("/" + ws.serviceName());
        });
    }
}