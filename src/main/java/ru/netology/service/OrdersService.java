package ru.netology.service;

import org.springframework.stereotype.Service;
import ru.netology.repository.OrdersRepository;

import java.util.List;

@Service
public class OrdersService {

    private final OrdersRepository repository;

    public OrdersService(OrdersRepository repository) {
        this.repository = repository;
    }

    public List<String> getProductsByNameCustomer(String name) {
        return repository.getProducts(name);
    }
}
