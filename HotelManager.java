import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class HotelManager {

    private final ArrayList<Room> rooms = new ArrayList<>();
    private final ArrayList<Booking> bookings = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);
    private final File bookingFile = new File("bookings.csv");

    public HotelManager() {
        seedRooms();
        loadBookings();
    }

    private void seedRooms() {
        rooms.add(new Room("S1", "Standard", 2000));
        rooms.add(new Room("S2", "Standard", 2000));
        rooms.add(new Room("D1", "Deluxe", 3500));
        rooms.add(new Room("D2", "Deluxe", 3500));
        rooms.add(new Room("SU1", "Suite", 7000));
    }

    private void loadBookings() {
        if (!bookingFile.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(bookingFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                bookings.add(Booking.fromCSV(line));
            }
        } catch (Exception e) {
            System.out.println("Error loading bookings file");
        }
    }

    private void saveBookings() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookingFile))) {
            for (Booking b : bookings) {
                bw.write(b.toCSV());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error saving bookings.");
        }
    }

    private boolean isAvailable(String roomId, LocalDate ci, LocalDate co) {
        for (Booking b : bookings) {
            if (b.getRoomId().equals(roomId)) {
                if (ci.isBefore(b.getCheckOut()) && co.isAfter(b.getCheckIn()))
                    return false;
            }
        }
        return true;
    }

    private String generateBookingId() {
        return "BKG" + (1000 + new Random().nextInt(9000));
    }

    private boolean processPayment(double amount) {
        System.out.println("Enter card number (16 digits): ");
        String card = sc.nextLine().trim();
        return card.matches("\\d{16}"); // simple simulation
    }

    public void searchRooms() {
        try {
            System.out.print("Enter room type: ");
            String type = sc.nextLine();

            System.out.print("Check-in (YYYY-MM-DD): ");
            LocalDate ci = LocalDate.parse(sc.nextLine());

            System.out.print("Check-out (YYYY-MM-DD): ");
            LocalDate co = LocalDate.parse(sc.nextLine());

            for (Room r : rooms) {
                if (r.getType().equalsIgnoreCase(type) && isAvailable(r.getId(), ci, co))
                    System.out.println(r);
            }

        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }

    public void bookRoom() {
        try {
            System.out.print("Guest Name: ");
            String guest = sc.nextLine();

            System.out.print("Room ID: ");
            String rid = sc.nextLine();

            System.out.print("Check-in (YYYY-MM-DD): ");
            LocalDate ci = LocalDate.parse(sc.nextLine());

            System.out.print("Check-out (YYYY-MM-DD): ");
            LocalDate co = LocalDate.parse(sc.nextLine());

            Room room = null;
            for (Room r : rooms) {
                if (r.getId().equalsIgnoreCase(rid)) room = r;
            }

            if (room == null) {
                System.out.println("Room not found!");
                return;
            }

            if (!isAvailable(rid, ci, co)) {
                System.out.println("Room not available.");
                return;
            }

            long nights = java.time.temporal.ChronoUnit.DAYS.between(ci, co);
            double amount = nights * room.getRatePerNight();

            System.out.println("Total Cost: ₹" + amount);

            boolean paid = processPayment(amount);
            String paymentStatus = paid ? "PAID" : "FAILED";

            if (!paid) {
                System.out.println("Payment Failed!");
                return;
            }

            Booking b = new Booking(generateBookingId(), rid, guest, ci, co, amount, paymentStatus);
            bookings.add(b);
            saveBookings();

            System.out.println("Booking Successful!");
            System.out.println(b);

        } catch (Exception e) {
            System.out.println("Error booking room.");
        }
    }

    public void cancelBooking() {
        System.out.print("Enter Booking ID: ");
        String id = sc.nextLine();

        bookings.removeIf(b -> b.getBookingId().equalsIgnoreCase(id));
        saveBookings();

        System.out.println("Booking cancelled.");
    }

    public void viewAllBookings() {
        bookings.forEach(System.out::println);
    }
}
