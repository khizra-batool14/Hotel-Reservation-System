import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "bookings.txt";

    // Save reservations to file
    public static void saveReservations(Hotel hotel) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Reservation reservation : hotel.getReservations()) {

                writer.println(
                        reservation.getCustomerName() + "," +
                        reservation.getCustomerPhone() + "," +
                        reservation.getRoom().getRoomNumber() + "," +
                        reservation.getNumberOfNights()
                );
            }

            System.out.println("Reservations saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving reservations.");
        }
    }

    // Load reservations from file
    public static void loadReservations(Hotel hotel) {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                String name = data[0];
                String phone = data[1];
                int roomNumber = Integer.parseInt(data[2]);
                int nights = Integer.parseInt(data[3]);

                hotel.bookRoom(name, phone, roomNumber, nights);
            }

        } catch (IOException e) {

            System.out.println("Error loading reservations.");

        } catch (Exception e) {

            System.out.println("Invalid booking file.");
        }
    }
}