package Enum;

public enum OrderStatus {
    PENDING("Waiting for payment"), // قيد الانتظار
    PAID("Paid, waiting to be shipped"), //مدفوع
    SHIPPED("On the way to the customer"), // تم الشحن
    DELIVERED("Delivered to the customer"), // تم التوصيل
    CANCELLED("Cancelled"); // ملغي

    private final String label;

    OrderStatus(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }

    public boolean canMoveTo(OrderStatus next){
        switch(this){
            case PENDING:
                return (next == CANCELLED ||  next == PAID);
            case PAID:
                return (next == SHIPPED ||  next == CANCELLED);
            case SHIPPED:
                return (next == DELIVERED);
            default:
                return false;
        }
    }
}