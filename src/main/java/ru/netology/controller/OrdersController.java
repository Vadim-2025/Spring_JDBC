package ru.netology.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.service.OrdersService;

import java.util.List;

@RestController
@RequestMapping("products/")
public class OrdersController {
    private final OrdersService service;

    public OrdersController(OrdersService service) {
        this.service = service;
    }

    @GetMapping("fetch-product")
    public List<String> getProductsName(@RequestParam(value = "name") String name) {

        return service.getProductsByNameCustomer(name);
    }
}