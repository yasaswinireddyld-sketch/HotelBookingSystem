import java.util.Scanner;
class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel("Grand Palace", "Bhimavaram");
        hotel.addRoom(new Room(101, "Single", 1000, true));
        hotel.addRoom(new Room(102, "Double", 2000, true));
        hotel.addRoom(new Room(103, "Deluxe", 3000, true));
        hotel.addRoom(new Room(104, "Suite", 5000, true));
        HotelManager manager = new HotelManager(hotel);
        int choice;
        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Display Hotel Details");
            System.out.println("2. Display Available Rooms");
            System.out.println("3. Add Customer");
            System.out.println("4. Display Customers");
            System.out.println("5. Book Room");
            System.out.println("6. Display Reservations");
            System.out.println("7. Cancel Reservation");
            System.out.println("8. Process Payment");
            System.out.println("9. Display Payments");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) 
            {
                case 1:
                    manager.displayHotelDetails();
                    break;
                case 2:
                    manager.displayAvailableRooms();
                    break;
                case 3:
                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    Customer customer = new Customer(
                        customerId, name, phone, email
                    );
                    manager.addCustomer(customer);
                    break;
                case 4:
                    manager.displayCustomers();
                    break;
                case 5:
                    System.out.print("Enter Customer ID: ");
                    int cId = sc.nextInt();
                    System.out.print("Enter Room Number: ");
                    int roomNumber = sc.nextInt();
                    sc.nextLine();
                    Customer selectedCustomer = null;
                    Room selectedRoom = null;
                    for (Customer c : manager.getCustomers()) {
                        if (c.getCustomerid() == cId) {
                            selectedCustomer = c;
                            break;
                        }
                    }

                    // Find Room
                    for (Room r : hotel.getRooms()) {
                        if (r.getRoomNumber() == roomNumber) {
                            selectedRoom = r;
                            break;
                        }
                    }

                    if (selectedCustomer != null && selectedRoom != null
                            && selectedRoom.isAvailable()) {
                        System.out.print("Enter Check-in Date: ");
                        String checkIn = sc.nextLine();
                        System.out.print("Enter Check-out Date: ");
                        String checkOut = sc.nextLine();
                        System.out.print("Enter Total Amount: ");
                        double amount = sc.nextDouble();
                        System.out.print("Enter Reservation ID: ");
                        int reservationId = sc.nextInt();
                        Reservation reservation = new Reservation(
                            reservationId,
                            selectedCustomer,
                            selectedRoom,
                            checkIn,
                            checkOut,
                            amount
                        );
                        manager.bookRoom(reservation);
                    } 
                    else 
                    {
                        System.out.println(
                            "Invalid Customer or Room Not Available!"
                        );
                    }
                    break;
                case 6:
                    manager.displayReservations();
                    break;
                case 7:
                    System.out.print("Enter Reservation ID: ");
                    int rId = sc.nextInt();
                    manager.cancelReservation(rId);
                    break;
                case 8:
                    System.out.print("Enter Reservation ID: ");
                    int paymentReservationId = sc.nextInt();
                    System.out.print("Enter Payment ID: ");
                    int paymentId = sc.nextInt();
                    sc.nextLine();
                    Reservation selectedReservation = null;
                    for (Reservation r : manager.getReservations()) 
                    {
                        if (r.getReservationId() == paymentReservationId)
                        {
                            selectedReservation = r;
                            break;
                        }
                    }
                    if (selectedReservation != null) 
                    {
                        System.out.print("Enter Payment Method (Cash/UPI/Card): ");
                        String method = sc.nextLine();
                        Payment payment = new Payment(
                            paymentId,
                            selectedReservation,
                            selectedReservation.getTotalAmount(),
                            method,
                            "Pending"
                        );
                        manager.processPayment(payment);
                    } 
                    else 
                    {
                        System.out.println("Reservation not found!");
                    }
                    break;
                case 9:
                    manager.displayPayments();
                    break;
                case 10:
                    System.out.println("Thank you for using our Hotel Reservation System!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 10);
        sc.close();
    }
}
