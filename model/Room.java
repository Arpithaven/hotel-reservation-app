package model;
import java.util.Objects;
public class Room implements IRoom {
    private String roomNumber;
    private Double price;
    private RoomType roomType;
    public Room(String roomNumber, Double price, RoomType roomType) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.roomType = roomType;
    }
    public String getRoomNumber() { return roomNumber; }
    public Double getRoomPrice() { return price; }
    public RoomType getRoomType() { return roomType; }
    public String toString() { return roomNumber; }
    public boolean equals(Object o){ return o instanceof Room && ((Room)o).roomNumber.equals(roomNumber);}
    public int hashCode(){ return Objects.hash(roomNumber); }
}
