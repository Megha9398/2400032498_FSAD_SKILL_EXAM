package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.entity.Payment;
import com.klef.fsad.exam.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController 
{

    @Autowired
    private PaymentService paymentService;

    // POST : Add Payment
    @PostMapping("/add")
    public String addPayment(@RequestBody Payment payment)
    {
        return paymentService.addPayment(payment);
    }

    // GET : View All Payments
    @GetMapping("/viewall")
    public List<Payment> viewAllPayments()
    {
        return paymentService.viewAllPayments();
    }
}
