package solidorder.model;

public class Order {

    private Customer customer;
    private double totalAmount;

    public Order(Customer customer,double totalAmount){
        this.customer=customer;
        this.totalAmount=totalAmount;
    }

    public Customer getCustomer(){
        return customer;
    }

    public double getTotalAmount(){
        return totalAmount;
    }
}