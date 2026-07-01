public class Reservation {

    private String customerName;
    private String customerPhone;
    private Room room;
    private int numberOfNights;
    private double totalAmount;

    // Constructor
    public Reservation(String customerName, String customerPhone,
                       Room room, int numberOfNights) {

        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.room = room;
        this.numberOfNights = numberOfNights;

        // Calculate total bill
        this.totalAmount = room.getPricePerNight() * numberOfNights;
    }

    // Getters
    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public Room getRoom() {
        return room;
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    // Display reservation details
    @Override
    public String toString() {

        return "Customer Name : " + customerName
                + "\nPhone Number : " + customerPhone
                + "\nRoom Number : " + room.getRoomNumber()
                + "\nRoom Type   : " + room.getRoomType()
                + "\nNights      : " + numberOfNights
                + "\nTotal Bill  : $" + String.format("%.2f", totalAmount);
    }
}