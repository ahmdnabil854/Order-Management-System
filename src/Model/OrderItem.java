package Model;

public class OrderItem {

    private final Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        if(product == null){
            throw new IllegalArgumentException("Product cannot be null");
        }

        if(quantity <= 0 || quantity > 50){
            throw new IllegalArgumentException("Quantity must be between 1 and 50");
        }

        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal(){
        return product.calculateItemTotal(quantity);
    }

    public void increaseQuantity(int extra){
        if(extra <= 0){
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        if(quantity + extra > 50){
            throw new IllegalArgumentException("Quantity must be less than or equal to 50");
        }

        this.quantity += extra;
    }
}