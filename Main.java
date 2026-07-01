import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Hotel hotel = new Hotel();

        // Load previous reservations
        FileManager.loadReservations(hotel);

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("   HOTEL RESERVATION SYSTEM");
            System.out.println("==================================");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservations");
            System.out.println("5. Make Payment");
            System.out.println("6. Save Reservations");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {

                case 1:

                    hotel.displayAvailableRooms();
                    break;

                case 2:

                    hotel.displayAvailableRooms();

                    System.out.print("\nEnter Customer Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = scanner.nextLine();

                    System.out.print("Enter Room Number: ");
                    int roomNumber = scanner.nextInt();

                    System.out.print("Enter Number of Nights: ");
                    int nights = scanner.nextInt();

                    hotel.bookRoom(name, phone, roomNumber, nights);

                    break;

                case 3:

                    System.out.print("Enter Room Number to Cancel: ");
                    int cancelRoom = scanner.nextInt();

                    hotel.cancelReservation(cancelRoom);

                    break;

                case 4:

                    hotel.displayReservations();

                    break;

                case 5:

                    if (hotel.getReservations().isEmpty()) {

                        System.out.println("No reservations found.");

                    } else {

                        System.out.print("Enter Room Number: ");
                        int paymentRoom = scanner.nextInt();

                        boolean found = false;

                        for (Reservation reservation : hotel.getReservations()) {

                            if (reservation.getRoom().getRoomNumber() == paymentRoom) {

                                Payment.processPayment(reservation);

                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Reservation not found.");
                        }
                    }

                    break;

                case 6:

                    FileManager.saveReservations(hotel);

                    break;

                case 7:

                    FileManager.saveReservations(hotel);

                    System.out.println("\nReservations saved.");
                    System.out.println("Thank you for using Hotel Reservation System!");

                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        scanner.close();
    }
}