package solidorder.discount;

public class NoDiscount implements DiscountStrategy {

    public double applyDiscount(double total){
        return total;
    }
}