
public class HotelBooking {

    String guestName;
    String roomType;
    int nights;

    HotelBooking() {
        this.guestName = "ishika";
        this.roomType = "standard";
        this.nights = 1;
    }

    HotelBooking(String guestName, String roomType, int nights) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    HotelBooking(HotelBooking other) {
        this.guestName = other.guestName;
        this.roomType = other.roomType;
        this.nights = other.nights;
    }

    public void display() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Nights: " + nights);
    }

    public static void main(String[] args) {
        HotelBooking defaultBooking = new HotelBooking();
        HotelBooking customBooking = new HotelBooking("ishika", "hasija", 3);
        HotelBooking copyBooking = new HotelBooking(customBooking);

        defaultBooking.display();
        customBooking.display();
        copyBooking.display();
    }
}
