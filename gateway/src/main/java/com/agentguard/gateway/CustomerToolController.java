package com.agentguard.gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerToolController {

    // Fake data for now: the point of v1 is who may call this, not the customer itself.
    record Customer(int id, String name, String plan) {}

    @GetMapping("/api/tools/customer-lookup")
    public Customer lookup() {
        return new Customer(42, "Test Customer", "premium");
    }
}
