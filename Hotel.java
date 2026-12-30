import java.io.Serializable;

public class Hotel implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int hotelId;
    private String hotelName;
    private String location;
    private String roomCategory;
    private double pricePerNight;
    private int availableRooms;

    public Hotel(int hotelId, String hotelName, String location,
                 String roomCategory, double pricePerNight,
                 int availableRooms) {

        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.location = location;
        this.roomCategory = roomCategory;
        this.pricePerNight = pricePerNight;
        this.availableRooms = availableRooms;
    }

    public int getHotelId() {
        return hotelId;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getRoomCategory() {
        return roomCategory;
    }

    public void setRoomCategory(String roomCategory) {
        this.roomCategory = roomCategory;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public int getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(int availableRooms) {
        this.availableRooms = availableRooms;
    }

    public void display() {
        System.out.println("\nHotel ID: " + hotelId);
        System.out.println("Hotel Name: " + hotelName);
        System.out.println("Location: " + location);
        System.out.println("Room Category: " + roomCategory);
        System.out.println("Price Per Night: " + pricePerNight);
        System.out.println("Available Rooms: " + availableRooms);
    }
}