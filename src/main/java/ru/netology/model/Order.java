package ru.netology.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Order {
    private int id;
    private String date;
    private long customerId;
    private String productName;
    private int amount;
    private Customer customer;
}