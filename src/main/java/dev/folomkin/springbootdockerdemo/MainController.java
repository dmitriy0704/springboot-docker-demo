package dev.folomkin.springbootdockerdemo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class MainController {

    @GetMapping
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok().body("Hello Spring Boot app K8s: root path");
    }

    @GetMapping("/healthz")
    public ResponseEntity<String> chekHealth() {
        return ResponseEntity.ok().body("Healthy");
    }

    @GetMapping("/readyz")
    public ResponseEntity<String> chekReady() {
        return ResponseEntity.ok().body("Ready");
    }
}
