import java.time.LocalDate;

public class Booking {
    private final String bookingId;
    private final String roomId;
    private final String guestName;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final double totalAmount;
    private final String paymentStatus;

    public Booking(String bookingId, String roomId, String guestName,
                   LocalDate checkIn, LocalDate checkOut,
                   double totalAmount, String paymentStatus) {

        this.bookingId = bookingId;
        this.roomId = roomId;
        this.guestName = guestName;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
    }

    public String getBookingId() { return bookingId; }
    public String getRoomId() { return roomId; }
    public String getGuestName() { return guestName; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public double getTotalAmount() { return totalAmount; }
    public String getPaymentStatus() { return paymentStatus; }

    public String toCSV() {
        return bookingId + "," + roomId + "," + guestName + "," +
               checkIn + "," + checkOut + "," + totalAmount + "," + paymentStatus;
    }

    public static Booking fromCSV(String line) {
        String[] p = line.split(",");
        return new Booking(
                p[0], p[1], p[2],
                LocalDate.parse(p[3]),
                LocalDate.parse(p[4]),
                Double.parseDouble(p[5]),
                p[6]
        );
    }

    @Override
    public String toString() {
        return String.format("BookingID: %s | Room: %s | Guest: %s | %s → %s | ₹%.2f | %s",
                bookingId, roomId, guestName, checkIn, checkOut, totalAmount, paymentStatus);
    }
}
