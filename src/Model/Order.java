package Model;
import Enum.*;

import java.util.*;

public class Order {

    private final String orderId;
    private final String customerName;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderStatus status =  OrderStatus.PENDING;
    private String paymentMethodName = "";
    private double paymentFee = 0.00;
    private double amountPaid = 0.00;
    public Order(String orderId, String customerName) {
        if(orderId == null || orderId.isBlank()){
            throw new IllegalArgumentException("Invalid order id");
        }

        if(customerName == null || customerName.isBlank()){
            throw new IllegalArgumentException("Invalid customer name");
        }

        this.orderId = "ORD-" + orderId;
        this.customerName = customerName.trim();
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public String getOrderId() {
        return orderId;
    }

    public double getPaymentFee() {
        return paymentFee;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public OrderItem addItem(Product product, int quantity){
        if(status != OrderStatus.PENDING){
            throw new IllegalStateException( "Items can only be changed while the order is PENDING. Current status: " + status);
        }

        if(product == null){
            throw new IllegalArgumentException("Product cannot be null");
        }

        for(OrderItem item : items){
            if(item.getProduct().getId().equals(product.getId())){
                item.increaseQuantity(quantity);
                return item;
            }
        }

        OrderItem item = new OrderItem(product, quantity);
        items.add(item);

        return item;
    }

    public void removeItem(String productId){
        if(status != OrderStatus.PENDING){
            throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: " + status);
        }

        for(OrderItem item : items){
            if(item.getProduct().getId().equalsIgnoreCase(productId)){
                items.remove(item);
                return;
            }
        }

        throw new IllegalArgumentException( "Product " + productId + " is not in order " + orderId + ".");
    }

    public double calculateTotal(){

        double total = 0.0;

        for(OrderItem item : items){
            total += item.getTotal();
        }

        return total;
    }

    public boolean pay(PaymentMethod method) {
        if (method == null) {
            throw new IllegalArgumentException("Payment method cannot be null");
        }

        if(!status.canMoveTo(OrderStatus.PAID)){
            throw new IllegalStateException("Cannot move order " + orderId + " from " + status + " to PAID.");
        }

        if(items.isEmpty()){
            throw new IllegalStateException("Cannot pay for an empty order.");
        }

        double total = calculateTotal();
        double fee = method.calculateFee(total);
        if(!method.pay(total + fee)){
            return false;
        }

        paymentMethodName =  method.getName();
        status = OrderStatus.PAID;
        paymentFee = fee;
        amountPaid = total + fee;
        return true;
    }

    private void checkCanMoveTo(OrderStatus status){
        if(!status.canMoveTo(status)){
            throw new IllegalStateException("Cannot move order " + orderId + " from " + status + " to " + status + ".");

        }
    }

    public void ship(){
        checkCanMoveTo(OrderStatus.SHIPPED);

        status = OrderStatus.SHIPPED;
    }

    public void deliver(){
        checkCanMoveTo(OrderStatus.DELIVERED);

        status = OrderStatus.DELIVERED;
    }

    public double cancel(){
        checkCanMoveTo(OrderStatus.CANCELLED);

        double refund = 0.00;

        if(status == OrderStatus.PAID){
            refund = amountPaid - paymentFee;
        }
        status = OrderStatus.CANCELLED;
        return refund;
    }
}