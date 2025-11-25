import java.io.Serializable;

/**
 * Room class represents a hotel room with its properties
 */
public class Room implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int roomId;
    private String roomNumber;
    private String roomType; // Single, Double, Deluxe
    private double pricePerDay;
    private boolean isAvailable;
    
    // Constructor
    public Room(int roomId, String roomNumber, String roomType, double pricePerDay, boolean isAvailable) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.isAvailable = isAvailable;
    }
    
    // Getters and Setters
    public int getRoomId() {
        return roomId;
    }
    
    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }
    
    public String getRoomNumber() {
        return roomNumber;
    }
    
    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    public String getRoomType() {
        return roomType;
    }
    
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
    
    public double getPricePerDay() {
        return pricePerDay;
    }
    
    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    @Override
    public String toString() {
        return String.format("Room ID: %d | Room Number: %s | Type: %s | Price/Day: Rs. %.2f | Available: %s",
                roomId, roomNumber, roomType, pricePerDay, isAvailable ? "Yes" : "No");
    }
}

