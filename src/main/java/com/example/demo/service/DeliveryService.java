package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Delivery;
import com.example.demo.repository.DeliveryRepository;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepository repo;
    public Delivery addDelivery(Delivery delivery) 
    {
        return repo.save(delivery);
    }
    public String deleteDelivery(Integer id) 
    {
        if (repo.existsById(id)) 
        {
            repo.deleteById(id);
            return "Delivery Deleted Successfully";
        } 
        else 
        {
            return "Delivery ID Not Found";
        }
    }
}