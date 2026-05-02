package com.server.model.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mortgage implements Serializable {
    private Long id;
    private BigDecimal amount;
    private Integer termMonths;
    private Double interestRate;
    private String issueDate;
}
