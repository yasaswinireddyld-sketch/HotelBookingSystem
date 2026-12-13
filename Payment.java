class Payment
{
    private int paymentId;
    private Reservation reservation;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;
    public Payment(int paymentId, Reservation reservation, double amount,
               String paymentMethod, String paymentStatus) 
    {
    this.paymentId = paymentId;
    this.reservation = reservation;
    this.amount = amount;
    this.paymentMethod = paymentMethod;
    this.paymentStatus = paymentStatus;
    }
public int getPaymentId() 
{
    return paymentId;
}
public Reservation getReservation() 
{
    return reservation;
}
public double getAmount() 
{
    return amount;
}
public String getPaymentMethod() 
{
    return paymentMethod;
}
public String getPaymentStatus() 
{
    return paymentStatus;
}
public void processPayment() 
{
    paymentStatus = "Successful";
    System.out.println("Payment processed successfully!");
    System.out.println("Payment Amount: Rs." + amount);
    System.out.println("Payment Method: " + paymentMethod);
    System.out.println("Payment Status: " + paymentStatus);
}
public void displayPaymentDetails() 
{
    System.out.println("\n===== PAYMENT DETAILS =====");
    System.out.println("Payment ID: " + paymentId);
    System.out.println("Reservation ID: " + reservation.getReservationId());
    System.out.println("Amount: Rs." + amount);
    System.out.println("Payment Method: " + paymentMethod);
    System.out.println("Payment Status: " + paymentStatus);
}
}