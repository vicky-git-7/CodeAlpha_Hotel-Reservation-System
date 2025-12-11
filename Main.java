public class Main {
    public static void main(String[] args) {

        HotelManager hm = new HotelManager();
        java.util.Scanner sc = new java.util.Scanner(System.in);

        while (true) {
            System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            String ch = sc.nextLine();

            switch (ch) {
                case "1": hm.searchRooms(); break;
                case "2": hm.bookRoom(); break;
                case "3": hm.cancelBooking(); break;
                case "4": hm.viewAllBookings(); break;
                case "5": 
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
