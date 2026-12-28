package Model;

public abstract class Product {
    private final String id;
    private final String name;
    private final double basePrice;

    public Product(String id, String name, double basePrice){

        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Product id must not be null or blank");
        }

        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Product name must not be null or blank");
        }

        if(basePrice <= 0){
            throw new IllegalArgumentException("Base price must be greater than 0");
        }

        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public abstract double calculateItemTotal(int quantity);

    public abstract String getPricingNote();

    protected void checkQuantity(int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
    }
}