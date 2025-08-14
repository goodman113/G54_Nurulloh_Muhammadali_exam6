package org.example.entity;

import lombok.Data;

@Data
public class Expense {
    public int id;
    private String categoryName;
    private String reason;
    private Double amount;
}
