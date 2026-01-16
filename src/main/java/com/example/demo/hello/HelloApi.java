package com.example.demo.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloApi {

    @GetMapping("/hello")
    public String hello() {
        return "Hello huy";
    }

    @GetMapping("/test")
    public String test() {
        return "test sp";
    }

    @GetMapping("/hello-json")
    public Map<String, String> helloJson() {
        return Map.of(
                "message", "Hello Spring Boot",
                "status", "SUCCESS"
        );
    }

    @GetMapping("/hello-name")
    public String helloName(@RequestParam String name) {
        return "Hello " + name;
    }


    @GetMapping("/api/info")
    public Map<String, String> infor() {
        Map<String, String> res = new HashMap<>();
        res.put("name", "Spring");
        res.put("version", "3.x");
        res.put("author", "Huy nè");
        return res;
    }
}
