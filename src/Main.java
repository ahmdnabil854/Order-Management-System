import Model.*;
import java.util.Scanner;

public class Main {
    public static Scanner input = new Scanner(System.in);
    public static Store store = new Store();

    public static String readText(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }
    public static int readInt(String message) {
        return Integer.parseInt(readText(message));
    }
    public static double readDouble(String message) {
        return Double.parseDouble(readText(message));
    }
    public static PaymentMethod choosePaymentMethod() {
        System.out.println("1. Cash on Delivery");
        System.out.println("2. Card");
        System.out.println("3. Wallet");
        int choice = readInt("Choose method: ");

        switch (choice) {
            case 1:
                return new CashOnDelivery();
            case 2:
                String holder = readText("Card holder name: ");
                String number = readText("Card number: ");
                double limit = readDouble("Available limit: ");
                return new CardPayment(holder, number, limit);
            case 3:
                String phone = readText("Phone number: ");
                double balance = readDouble("Balance: ");
                return new WalletPayment(phone, balance);
            default:
                throw new IllegalArgumentException("Invalid payment method.");
        }
    }

    public static void viewProducts(){
        System.out.println("--- Product Catalog ---");
        System.out.printf("%-4s %-18s %8s  %s%n", "ID", "Name", "Price", "Pricing");

        for(Product p : store.getCatalog()){
            System.out.printf("%-4s %-18s %8.2f  %s%n",
                    p.getId(), p.getName(), p.getBasePrice(), p.getPricingNote());
        }
    }
    public static void addOrder(String customerName){
        Order order = store.createOrder(customerName);
        System.out.println("Order " + order.getOrderId() + " created for " +  customerName);
    }
    public static void addProduct(String orderId, String productId, int quantity){
        Order order = store.findOrder(orderId);
        Product product = store.findProduct(productId);
        OrderItem item = order.addItem(product, quantity);
        System.out.printf("Added %d x %s to %s. Now: quantity %d, line total %.2f%n", quantity, product.getName(), order.getOrderId(), item.getQuantity(), item.getTotal());
    }
    public static void removeProduct(String orderId, String productId){
        Order order = store.findOrder(orderId);
        Product product = store.findProduct(productId);
        order.removeItem(productId);
        System.out.printf("Removed %s from %s. New total: %.2f%n", product.getId(), order.getOrderId(), order.calculateTotal());
    }
    public static void viewOrderDetails(String orderId){
        Order order = store.findOrder(orderId);

        System.out.println("Order: " + order.getOrderId() + " Customer: " + order.getCustomerName());
        System.out.println("Status: " + order.getStatus() + " (" + order.getStatus().getLabel() + ")");

        if(order.getItems().isEmpty()){
            System.out.println("no items yet");
        }
        else{
            int i = 1;
            for (OrderItem item : order.getItems()) {   // منتجات الأوردر ده بس
                System.out.printf("%d %s %d %.2f%n", i, item.getProduct().getName(), item.getQuantity(), item.getTotal());
                i++;
            }
        }

        System.out.printf("Order Total: %.2f%n", order.calculateTotal());

        if (!order.getPaymentMethodName().isEmpty()) {
            System.out.println("Paid with: " + order.getPaymentMethodName());
            System.out.printf("Fee: %.2f | Amount charged: %.2f%n",
                    order.getPaymentFee(), order.getAmountPaid());
        }
    }
    public static void payOrder(String orderId, PaymentMethod method){
        Order order = store.findOrder(orderId);
        System.out.printf("Order total: %.2f%n", order.calculateTotal());

        if (order.pay(method)) {
            System.out.println("Payment successful with " + method.getName() + ".");
            System.out.printf("Order total: %.2f | Fee: %.2f | Amount charged: %.2f%n", order.calculateTotal(), order.getPaymentFee(), order.getAmountPaid());
            System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
        } else {
            System.out.println("Payment declined by " + method.getName() + ". Order " + order.getOrderId() + " is still " + order.getStatus() + ".");
        }
    }
    public static void shipOrder(String orderId){
        Order order = store.findOrder(orderId);
        order.ship();
        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
    }
    public static void deliveredOrder(String orderId){
        Order order = store.findOrder(orderId);
        order.deliver();
        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
    }
    public static void cancelOrder(String orderId){
        Order order = store.findOrder(orderId);
        double refund = order.cancel();
        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");

        if (refund > 0) {
            System.out.printf("Refund: %.2f (the payment fee of %.2f is not refunded)%n", refund, order.getPaymentFee());
        } else {
            System.out.println("No refund is needed.");
        }
    }
    public static void viewAllOrders(){
        if(store.getAllOrders().isEmpty()){
            System.out.println("No orders yet.");
            return;
        }

        System.out.println("--- All Orders ---");

        for(Order order : store.getAllOrders()){
            System.out.printf("%s %s %d %.2f %s%n", order.getOrderId(), order.getCustomerName(), order.getItems().size(), order.calculateTotal(), order.getStatus());
        }
    }
    public static void exit(){
        System.out.println("Goodbye!");
    }

    public static void displayMenu(){
        System.out.println("===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
    }
    public static void runMenu(){

        while (true) {
            displayMenu();

            try {
                int choice = readInt("Choose an option: ");
                    switch (choice) {
                        case 1:
                            viewProducts();
                            break;
                        case 2:
                            addOrder(readText("Enter Customer Name: "));
                            break;
                        case 3:
                            String orderId = readText("Enter Order ID: ");
                            String productId = readText("Enter Product ID: ");
                            addProduct(orderId, productId, readInt("Enter Quantity: "));
                            break;
                        case 4:
                            removeProduct(readText("Enter Order ID: "), readText("Enter Product ID: "));
                            break;
                        case 5:
                            viewOrderDetails(readText("Enter Order ID: "));
                            break;
                        case 6:
                            payOrder(readText("Enter Order ID: "), choosePaymentMethod());
                            break;
                        case 7:
                            shipOrder(readText("Enter Order ID: "));
                            break;
                        case 8:
                            deliveredOrder(readText("Enter Order ID: "));
                            break;
                        case 9:
                            cancelOrder(readText("Enter Order ID: "));
                            break;
                        case 10:
                            viewAllOrders();
                            break;
                        case 0:
                            exit();
                            break;
                        default:
                            System.out.println("Error: Invalid option. Please choose a number from the menu.");
                    }
                } catch (NumberFormatException e) {
                     System.out.println("Error: Please enter a valid number.");
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }

    public static void main(String[] args){
        runMenu();
    }
}