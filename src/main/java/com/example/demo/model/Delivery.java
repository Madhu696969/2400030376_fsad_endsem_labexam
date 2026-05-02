package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Date;

@Entity
public class Delivery 
{
    @Id
    private Integer deliveryId; 

    private String name;
    
    private String status;
    public Delivery() {}

    public Delivery(Integer deliveryId, String name, Date deliveryDate, String status, String address, String contact) {
        this.deliveryId = deliveryId;
        this.name = name;
        this.status = status;
    }
    public Integer getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(Integer deliveryId) {
        this.deliveryId = deliveryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}