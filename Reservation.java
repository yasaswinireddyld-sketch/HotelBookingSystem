class Reservation
{
    private int reservationId;
    private Customer customer;
    private Room room;
    private String checkInDate;
    private String checkOutDate;
    private double totalAmount;
    public Reservation(int reservationId, Customer customer, Room room,
                   String checkInDate, String checkOutDate, double totalAmount)
    {
    this.reservationId = reservationId;
    this.customer = customer;
    this.room = room;
    this.checkInDate = checkInDate;
    this.checkOutDate = checkOutDate;
    this.totalAmount = totalAmount;
    }
public int getReservationId() 
{
    return reservationId;
}
public Customer getCustomer() 
{
    return customer;
}
public Room getRoom() 
{
    return room;
}
public String getCheckInDate() 
{
    return checkInDate;
}
public String getCheckOutDate() 
{
    return checkOutDate;
}
public double getTotalAmount() 
{
    return totalAmount;
}
public void displayReservationDetails()
{
    System.out.println("\n===== RESERVATION DETAILS =====");
    System.out.println("Reservation ID: " + reservationId);
    System.out.println("Customer Name: " + customer.getName());
    System.out.println("Room Number: " + room.getRoomNumber());
    System.out.println("Check-in Date: " + checkInDate);
    System.out.println("Check-out Date: " + checkOutDate);
    System.out.println("Total Amount: Rs." + totalAmount);
}
public void cancelReservation() 
{
    room.setAvailable(true);
    System.out.println("Reservation cancelled successfully!");
}
}