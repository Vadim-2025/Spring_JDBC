package ru.netology.repository;

import java.util.List;

public interface OrdersRepository {

    List<String> getProducts(String nameCustomer);
}