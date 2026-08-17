package com.example.katinat.models;

public class Order {
    private String orderId;
    private String customerName;
    private String orderDate;
    private String status;

    public Order(String orderId, String customerName, String orderDate, String status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderDate = orderDate;
        this.status = status;
    }

    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getOrderDate() { return orderDate; }
    public String getStatus() { return status; }
}
