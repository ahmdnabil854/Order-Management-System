package Model;

import java.util.*;

public class Store {
    private List<Product> catalog = new ArrayList<>();
    private List<Order> orders =  new ArrayList<>();
    private int nextOrderNumber = 1001;

    public Store() {
        catalog.add(new RegularProduct("P1", "Wireless Mouse", 350.00));
        catalog.add(new BulkProduct("P2", "USB-C Cable", 120.00, 5, 10.00));
        catalog.add(new FragileProduct("P3", "Glass Vase", 480.00, 30.00));
        catalog.add(new BulkProduct("P4", "Notebook A5", 45.00, 10, 15.00));
        catalog.add(new RegularProduct("P5", "Desk Lamp", 900.00));
        catalog.add(new FragileProduct("P6", "Ceramic Mug Set", 260.00, 20.00));
    }

    public List<Product> getCatalog(){
        return List.copyOf(catalog);
    }

    public Product findProduct(String productId){
        if(productId != null){
            productId = productId.trim();

            for(Product p : catalog){
                if(p.getId().equalsIgnoreCase(productId)){
                    return p;
                }
            }
        }

        throw new IllegalArgumentException("Product not found: " + productId + ".");
    }

    public Order createOrder(String customerName){
        orders.add(new Order("ORD-" + nextOrderNumber, customerName));
        nextOrderNumber++;

        return orders.getLast();
    }

    public Order findOrder(String orderId){
        if(orderId != null){
            orderId = orderId.trim();

            for(Order o : orders){
                if(o.getOrderId().equalsIgnoreCase(orderId)){
                    return o;
                }
            }
        }

        throw new IllegalArgumentException("Order not found: " + orderId + ".");
    }

    public List<Order> getAllOrders(){
        return List.copyOf(orders);
    }
}