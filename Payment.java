public class Payment {

    // Process payment
    public static void processPayment(Reservation reservation) {

        System.out.println("\n=================================");
        System.out.println("        PAYMENT RECEIPT");
        System.out.println("=================================");

        System.out.println("Customer Name : " + reservation.getCustomerName());
        System.out.println("Room Number   : " + reservation.getRoom().getRoomNumber());
        System.out.println("Room Type     : " + reservation.getRoom().getRoomType());
        System.out.println("Nights Stayed : " + reservation.getNumberOfNights());

        System.out.printf("Amount Paid   : $%.2f%n",
                reservation.getTotalAmount());

        System.out.println("Payment Status: SUCCESS");

        System.out.println("=================================");
        System.out.println("Thank you for choosing our hotel!");
        System.out.println("=================================");
    }
}