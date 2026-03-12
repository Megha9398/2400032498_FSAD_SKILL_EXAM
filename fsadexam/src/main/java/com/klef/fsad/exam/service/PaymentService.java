package com.klef.fsad.exam.service;

import java.util.List;
import com.klef.fsad.exam.entity.Payment;

public interface PaymentService 
{
    public String addPayment(Payment payment);
    public List<Payment> viewAllPayments();
}
