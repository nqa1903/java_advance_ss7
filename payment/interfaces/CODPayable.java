package payment.interfaces;

public interface CODPayable extends PaymentMethod {

    void processCOD(double amount);

}