package com.example.commonapi.controller;

import com.example.commonapi.model.EcommercePayload;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EcommerceController {

    @PostMapping("/api/ecommerce")
    public String processEcommercePayload(@RequestBody EcommercePayload payload) {
        // Process the payload here
        return "Payload received successfully!";
    }
}
