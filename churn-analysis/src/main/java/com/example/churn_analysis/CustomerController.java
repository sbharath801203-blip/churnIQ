package com.example.churn_analysis;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.math.BigDecimal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @GetMapping("/contract-analysis")
    public List<Map<String, Object>> getContractAnalysis() {

        List<Object[]> rows =
                customerRepository.getContractAnalysis();

        return rows.stream().map(row -> {
            Map<String, Object> result = new LinkedHashMap<>();

            result.put("contractType", row[0]);
            result.put("totalCustomers", row[1]);
            result.put("churnedCustomers", row[2]);
            result.put("churnPercentage",
                    row[3] == null ? BigDecimal.ZERO : row[3]);

            return result;
        }).toList();
    }
}