package org.example.structural.facade;

public class OrderFacade {
    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final ShippingService shippingService;
    private final NotificationService notificationService;

    public OrderFacade (InventoryService inventoryService,
                        PaymentService paymentService,
                        ShippingService shippingService,
                        NotificationService notificationService) {
        this.inventoryService = inventoryService;
        this.paymentService = paymentService;
        this.shippingService = shippingService;
        this.notificationService = notificationService;
    }

    public OrderResult placeOrder(OrderRequest request) {
        InventoryCheck inventoryCheck = inventoryService.checkAvailability(request.getItems());
        if(!inventoryCheck.isAvailable()) {
            return OrderResult.outOfStock(inventoryCheck.getUnavailableItems());
        }

        PaymentResult paymentResult = paymentService.charge(
                request.getCustomerId(), request.getTotalAmount()
        );
        if (!paymentResult.isSuccessful()) {
            return OrderResult.paymentFailed(paymentResult.getErrorMessage());
        }

        inventoryService.reserve(request.getItems());

        ShippingLabel label;
        try {
            label = shippingService.createLabel(
                    request.getShippingAddress(), request.getItems()
            );
        } catch (ShippingException e) {
            paymentService.refund(paymentResult.getTransactionId());
            inventoryService.release(request.getItems());
            return OrderResult.shippingFailed(e.getMessage());
        }

        Order order = new Order(request, paymentResult.getTransactionId(), label.getTrackingNumber());
        notificationService.sendOrderConfirmation(request.getCustomerId(), order);

        return OrderResult.success(order.getId(), label.getTrackingNumber());
    }
}

class InventoryService {
    public InventoryCheck checkAvailability(String items) {
        return null;
    }

    public void reserve(String items) {

    }

    public void release(String items) {

    }

}

class PaymentService {
    public PaymentResult charge(String customerId, String totalAmout) {
        return null;
    }

    public void refund(String transactionAmount) {

    }
}

class ShippingService {
    public ShippingLabel createLabel(String shippingAddress, String items) {
        return null;
    }
}

class OrderRequest {
    public String getItems() {
        return null;
    }

    public String getCustomerId() {
        return null;
    }

    public String getTotalAmount() {
        return null;
    }

    public String getShippingAddress() {
        return null;
    }
}

class OrderResult {
    public static OrderResult success(String orderId, String trackingNumber) {
        return null;
    }

    public static OrderResult outOfStock(String unavailableItems) {
        return null;
    }

    public static OrderResult paymentFailed(String errorMessage) {
        return null;
    }

    public static OrderResult shippingFailed(String errorMessage) {
        return null;
    }
}

class Order {
    public Order(OrderRequest orderRequest, String transactionId, String trackingNumber) {

    }

    public String getId() {
        return null;
    }


}

class ShippingLabel {
    public String getTrackingNumber() {
        return null;
    }
}

class InventoryCheck {
    public String getUnavailableItems() {
        return null;
    }

    public boolean isAvailable() {
        return false;
    }
}

class PaymentResult {


    public String getTransactionId() {
        return null;
    }

    public boolean isSuccessful() {
        return false;
    }

    public String getErrorMessage() {
        return null;
    }
}

class ShippingException extends RuntimeException {

}

class NotificationService {
    public void sendOrderConfirmation(String customerId, Order order) {

    }
}
