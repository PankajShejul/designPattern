package org.example.behavioural.observer.listener.impl;

import org.example.behavioural.observer.dto.OrderEvent;
import org.example.behavioural.observer.dto.OrderStatus;
import org.example.behavioural.observer.listener.OrderEventListener;

public class EmailNotifier implements OrderEventListener {
    private final EmailService emailService;
    private final CustomerRepository customerRepository;

    public EmailNotifier(EmailService emailService, CustomerRepository customerRepository) {
        this.emailService = emailService;
        this.customerRepository = customerRepository;
    }

    @Override
    public void onOrderStatusChanged(OrderEvent orderEvent) {
        if (orderEvent.getNewStatus() == OrderStatus.SHIPPED) {
            Customer customer = customerRepository.findByOrderId(orderEvent.getOrderId());
            emailService.send(customer.getEmail(), "Your order has shipped");
        }
    }
}

class EmailService {
    void send(String email, String message) {}
}

class CustomerRepository {
    Customer findByOrderId(String orderId) {
        return null;
    }
}

class Customer {
    String getEmail() {
        return "";
    }
}
