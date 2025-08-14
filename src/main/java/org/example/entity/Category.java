package org.example.entity;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
@Data
public class Category {
    private int id;
    private String name;
    private List<Expense> expenses= new ArrayList<Expense>();
}
