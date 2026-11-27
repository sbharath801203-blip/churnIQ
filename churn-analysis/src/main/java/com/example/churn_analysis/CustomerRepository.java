package com.example.churn_analysis;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CustomerRepository
        extends JpaRepository<Customer, String> {

    @Query(value = """
        SELECT
            contract_type AS contractType,
            COUNT(*) AS totalCustomers,
            SUM(CASE
                WHEN churn_status = 'Yes' THEN 1
                ELSE 0
            END) AS churnedCustomers,
            ROUND(
                SUM(CASE
                    WHEN churn_status = 'Yes' THEN 1
                    ELSE 0
                END) * 100.0 / COUNT(*), 2
            ) AS churnPercentage
        FROM customers
        GROUP BY contract_type
        """, nativeQuery = true)
    List<Object[]> getContractAnalysis();
}