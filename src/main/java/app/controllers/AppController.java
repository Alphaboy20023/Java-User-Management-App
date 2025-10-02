package app.controllers;  
// mvn spring-boot:run -DskipTests to run server or mvn spring-boot:run

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

    @GetMapping("/")
    public String home() {
        return "Hello, welcome to springboot, cool!";
    }
}
