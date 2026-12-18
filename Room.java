public class Room {

    // Room properties
    private int roomNumber;
    private String roomType;
    private double price;
    private boolean isAvailable;


    public double getPrice() {
        return price;
    }



    public int getRoomNumber() {
    return roomNumber;
}

public String getRoomType() {
    return roomType;
}


public boolean getAvailability() {
    return isAvailable;
}
    // Constructor
    public Room(int roomNumber, String roomType, double price) {

        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.isAvailable = true;
    }

    // Display room details
    public void displayRoomDetails() {

        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price: Rs. " + price);
        System.out.println("Available: " + isAvailable);
        System.out.println("-------------------------");
    }

    public void bookRoom() {

        if (isAvailable) {

            isAvailable = false;
            System.out.println("Room booked successfully!");

        } else {

            System.out.println("Sorry! Room is already booked.");

        }
    }
public void cancelRoom() {

    if (!isAvailable) {

        isAvailable = true;
        System.out.println("Booking cancelled successfully!");

    } else {

        System.out.println("This room is not booked.");

    }
}
}
