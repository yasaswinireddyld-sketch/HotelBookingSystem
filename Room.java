
public class Room 
{
    private int roomNo;
    private String roomtype;
    private double price;
    private boolean isAvalible;
    public Room(int roomNo, String roomtype, double price, boolean isAvalible) {
        this.roomNo = roomNo;
        this.roomtype = roomtype;
        this.price = price;
        this.isAvalible = isAvalible;
    }
    public int getRoomNumber() 
    {
        return roomNo;
    }
    public String getRoomType() 
    {
        return roomtype;
    }
    public double getPrice() 
    {
        return price;
    }
    public boolean isAvailable() 
    {
        return isAvalible;
    }
    public void setRoomType(String roomtype) 
    {
        this.roomtype = roomtype;
    }
    public void setPrice(double price) 
    {
        this.price = price;
    }
    public void setAvailable(boolean available)
    {
        isAvalible = available;
    }
    public void displayRoomDetails() {
        System.out.println("Room Number: " + roomNo);
        System.out.println("Room Type: " + roomtype);
        System.out.println("Room Price Per Day: " + price);
        System.out.println("Is Available: " + isAvalible);
    }
}
