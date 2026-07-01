import java.util.ArrayList;

public class Hotel {

    private ArrayList<Room> rooms;
    private ArrayList<Reservation> reservations;

    // Constructor
    public Hotel() {

        rooms = new ArrayList<>();
        reservations = new ArrayList<>();

        // Standard Rooms
        rooms.add(new Room(101, "Standard", 100));
        rooms.add(new Room(102, "Standard", 100));
        rooms.add(new Room(103, "Standard", 100));

        // Deluxe Rooms
        rooms.add(new Room(201, "Deluxe", 180));
        rooms.add(new Room(202, "Deluxe", 180));

        // Suite Rooms
        rooms.add(new Room(301, "Suite", 300));
        rooms.add(new Room(302, "Suite", 300));
    }

    // Display Available Rooms
    public void displayAvailableRooms() {

        System.out.println("\n========== AVAILABLE ROOMS ==========");

        boolean found = false;

        for (Room room : rooms) {

            if (room.isAvailable()) {
                System.out.println(room);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    // Find Room by Number
    public Room findRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }

    // Book Room
    public boolean bookRoom(String name,
                            String phone,
                            int roomNumber,
                            int nights) {

        Room room = findRoom(roomNumber);

        if (room == null) {
            System.out.println("Room not found.");
            return false;
        }

        if (!room.isAvailable()) {
            System.out.println("Room is already booked.");
            return false;
        }

        room.setAvailable(false);

        Reservation reservation =
                new Reservation(name, phone, room, nights);

        reservations.add(reservation);

        System.out.println("\nRoom booked successfully!");

        return true;
    }

    // Cancel Reservation
    public boolean cancelReservation(int roomNumber) {

        for (int i = 0; i < reservations.size(); i++) {

            Reservation reservation = reservations.get(i);

            if (reservation.getRoom().getRoomNumber() == roomNumber) {

                reservation.getRoom().setAvailable(true);

                reservations.remove(i);

                System.out.println("Reservation cancelled.");

                return true;
            }
        }

        System.out.println("Reservation not found.");

        return false;
    }

    // Display Reservations
    public void displayReservations() {

        System.out.println("\n========== RESERVATIONS ==========");

        if (reservations.isEmpty()) {

            System.out.println("No reservations found.");

            return;
        }

        for (Reservation reservation : reservations) {

            System.out.println("--------------------------------");
            System.out.println(reservation);
        }
    }

    // Getters
    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }
}