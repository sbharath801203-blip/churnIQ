package com.example.churn_analysis;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @Column(name = "customer_id")
    private String customerId;

    private Integer tenure;

    @Column(name = "monthly_charges")
    private BigDecimal monthlyCharges;

    @Column(name = "contract_type")
    private String contractType;

    @Column(name = "churn_status")
    private String churnStatus;

    public Customer() {
    }

    public String getCustomerId() {
        return customerId;
    }

    public Integer getTenure() {
        return tenure;
    }

    public BigDecimal getMonthlyCharges() {
        return monthlyCharges;
    }

    public String getContractType() {
        return contractType;
    }

    public String getChurnStatus() {
        return churnStatus;
    }
}