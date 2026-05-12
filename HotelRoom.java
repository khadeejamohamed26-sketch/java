class HotelRoom {

    int roomNumber;
    String roomType;
    double pricePerNight;
    boolean isBooked;

    // Non-parameterized constructor
    HotelRoom() {
        roomNumber = 0;
        roomType = "Standard";
        pricePerNight = 5000.0;
        isBooked = false;
    }

    // Parameterized constructor
    HotelRoom(int roomNum, String type, double price, boolean book) {
        roomNumber = roomNum;
        roomType = type;
        pricePerNight = price;
        isBooked = book;
    }

    // Book room method
    double bookRoom(int nights) {

        if (isBooked == true) {
            System.out.println("Room is already booked.");
            return 0.0;
        }
        else {
            isBooked = true;
            return pricePerNight * nights;
        }
    }

    // Checkout method
    void checkoutRoom() {
        isBooked = false;
        System.out.println("Room " + roomNumber + " is now available.");
    }

    // Room summary method
    String getRoomSummary() {

        return "Room " + roomNumber + " - " + roomType +
               " - Rs. " + pricePerNight +
               " per night - Booked: " + isBooked;
    }

    // Main method
    public static void main(String[] args) {

        HotelRoom room1 = new HotelRoom();

        HotelRoom room2 = new HotelRoom(101, "Superior", 9000.0, false);

        double totalCost = room2.bookRoom(3);
        System.out.println("Total Cost: Rs. " + totalCost);

        room2.bookRoom(2);

        room2.checkoutRoom();

        double newCost = room2.bookRoom(2);
        System.out.println("New Booking Cost: Rs. " + newCost);

        System.out.println(room1.getRoomSummary());
        System.out.println(room2.getRoomSummary());
    }
}