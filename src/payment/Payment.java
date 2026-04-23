package payment;

import java.util.UUID;

public class Payment {
    private String id;
    private PaymentStatus status;
    private double amount;
    private PaymentMethod method;

    public Payment(double amount, PaymentMethod method){
        this.id = UUID.randomUUID().toString();
        this.status = PaymentStatus.PENDING;
        this.amount = amount;
        this.method = method;
    }

    public String getId(){
        return id;
    }

    public PaymentMethod getPaymentMethod(){
        return method;
    }

    public double getAmount(){
        return amount;
    }

    public void updatePaymentMethod(PaymentMethod method){
        if(!status.equals(PaymentStatus.PENDING)){
            System.out.println(
                "payment already processed"
            );
            return;
        }

        this.method = method;
    }

    public PaymentStatus getStatus(){
        return status;
    }

    public void processPayment(){
        this.status = PaymentStatus.COMPLETED;
    }
}
