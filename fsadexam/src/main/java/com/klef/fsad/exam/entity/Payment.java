package com.klef.fsad.exam.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "payment_table")
public class Payment 
{
    @Id
    private int paymentId;   // must be given manually

    private String name;
    private String date;
    private String status;
    private double amount;

    // Default Constructor
    public Payment() {}

    // Parameterized Constructor
    public Payment(int paymentId, String name, String date, String status, double amount) {
        this.paymentId = paymentId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.amount = amount;
    }

    // Getters and Setters

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
