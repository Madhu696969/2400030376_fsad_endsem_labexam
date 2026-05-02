package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Delivery;
import com.example.demo.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController 
{
    @Autowired
    private DeliveryService service;
    @PostMapping("/add")
    public Delivery addDelivery(@RequestBody Delivery delivery) 
    {
        return service.addDelivery(delivery);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteDelivery(@PathVariable Integer id) 
    {
        return service.deleteDelivery(id);
    }
}