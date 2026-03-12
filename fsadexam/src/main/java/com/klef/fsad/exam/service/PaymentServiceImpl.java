package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Payment;
import com.klef.fsad.exam.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService
{

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public String addPayment(Payment payment) 
    {
        paymentRepository.save(payment);
        return "Payment Added Successfully";
    }

    @Override
    public List<Payment> viewAllPayments() 
    {
        return paymentRepository.findAll();
    }

}
