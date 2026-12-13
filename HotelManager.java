import java.util.ArrayList;
class HotelManager 
{
    private Hotel hotel;
    private ArrayList<Customer> customers;
    private ArrayList<Reservation> reservations;
    private ArrayList<Payment> payments;
    public HotelManager(Hotel hotel) 
    {
    this.hotel = hotel;
    this.customers = new ArrayList<>();
    this.reservations = new ArrayList<>();
    this.payments = new ArrayList<>();
    }
    public void addCustomer(Customer customer) 
    {
    customers.add(customer);
    System.out.println("Customer added successfully!");
    }
    public void displayCustomers() 
    {
    System.out.println("\n===== CUSTOMER LIST =====");
    for (Customer customer : customers) 
    {
        customer.displayCustomerDetails();
        System.out.println("--------------------");
    }
    }
    public ArrayList<Customer> getCustomers()
    {
    return customers;
    }
public ArrayList<Reservation> getReservations() 
{
    return reservations;
}
   public void displayAvailableRooms()
   {
    System.out.println("\n===== AVAILABLE ROOMS =====");
    for (Room room : hotel.getRooms())
    {
        if (room.isAvailable())
        {
            room.displayRoomDetails();
            System.out.println("--------------------");
        }
    }
   }
   public void bookRoom(Reservation reservation)
{
    Room room = reservation.getRoom();
    if (room.isAvailable()) 
    {
        room.setAvailable(false);
        reservations.add(reservation);
        System.out.println("Room booked successfully!");
    } 
    else 
    {
        System.out.println("Sorry! Room is not available.");
    }
}
public void displayReservations() 
{
    System.out.println("\n===== RESERVATION LIST =====");
    for (Reservation reservation : reservations) 
    {
        reservation.displayReservationDetails();
        System.out.println("--------------------");
    }
}
public void cancelReservation(int reservationId) 
{
    for (Reservation reservation : reservations) 
    {
        if (reservation.getReservationId() == reservationId) 
        {
            reservation.cancelReservation();
            reservations.remove(reservation);
            return;
        }
    }
    System.out.println("Reservation not found!");
}
public void processPayment(Payment payment) 
{
    payment.processPayment();
    payments.add(payment);
    System.out.println("Payment added to records successfully!");
}
public void displayPayments()
{
    System.out.println("\n===== PAYMENT HISTORY =====");
    for (Payment payment : payments) 
    {
        payment.displayPaymentDetails();
        System.out.println("--------------------");
    }
}
public void displayHotelDetails() 
{
    hotel.displayHotelDetails();
}
}