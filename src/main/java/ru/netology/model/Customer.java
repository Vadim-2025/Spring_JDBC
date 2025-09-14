package ru.netology.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Customer {
    private int id;
    private String name;
    private String surname;
    private int age;
    private String phone_number;
}