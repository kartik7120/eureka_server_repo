package com.example.AI_Investigator_Eureka_Server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class AiInvestigatorEurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiInvestigatorEurekaServerApplication.class, args);
    }

}
