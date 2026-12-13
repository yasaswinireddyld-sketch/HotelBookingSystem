import java.util.ArrayList;
class Hotel
{
    private String hotelName;
    private String location;
    private ArrayList<Room> rooms;
    Hotel(String hotelName,String location)
    {
        this.hotelName=hotelName;
        this.location=location;
        this.rooms=new ArrayList<>();
    }
   public void addRoom(Room room)
    {
        rooms.add(room);
        System.out.println("Room added successfully!");
    }
    public void displayHotelDetails() 
    {
        System.out.println("\n===== HOTEL DETAILS =====");
        System.out.println("Hotel Name: " + hotelName);
        System.out.println("Location: " + location);
        System.out.println("Total Rooms: " + rooms.size());
    }
    public void displayAllRooms() 
    {
        System.out.println("\n===== ROOM DETAILS =====");
        for (Room room : rooms) 
        {
            room.displayRoomDetails();
            System.out.println("--------------------");
        }
    }
    public String getHotelName() 
    {
        return hotelName;
    }

    public String getLocation() 
    {
        return location;
    }

    public ArrayList<Room> getRooms()
    {
        return rooms;
    }
}

