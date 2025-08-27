import java.util.*;

// ----- Room Class -----
class Room {
    int roomNumber;
    String type;
    boolean isBooked;

    Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isBooked = false;
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " (" + type + ") - " + (isBooked ? "Booked" : "Available");
    }
}

// ----- Booking Class -----
class Booking {
    int bookingId;
    String customerName;
    Room room;

    Booking(int bookingId, String customerName, Room room) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.room = room;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId + " | " + customerName + " | " + room;
    }
}

// ----- Main Class -----
public class HotelManagement {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Room> rooms = new ArrayList<>();
    static HashMap<Integer, Booking> bookings = new HashMap<>();
    static int bookingCounter = 1;

    public static void main(String[] args) {
        // Add some sample rooms
        rooms.add(new Room(101, "Single"));
        rooms.add(new Room(102, "Double"));
        rooms.add(new Room(103, "Suite"));

        int choice;
        do {
            System.out.println("\n--- Hotel Management System ---");
            System.out.println("1. Show All Rooms");
            System.out.println("2. Make Reservation");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View All Bookings");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: showRooms(); break;
                case 2: makeReservation(); break;
                case 3: cancelReservation(); break;
                case 4: viewBookings(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    static void showRooms() {
        System.out.println("\n--- Room List ---");
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    static void makeReservation() {
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        showRooms();
        System.out.print("Enter room number to book: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num && !r.isBooked) {
                r.isBooked = true;
                Booking b = new Booking(bookingCounter++, name, r);
                bookings.put(b.bookingId, b);
                System.out.println("✅ Reservation successful! " + b);
                return;
            }
        }
        System.out.println("⚠️ Room not available!");
    }

    static void cancelReservation() {
        System.out.print("Enter booking ID to cancel: ");
        int id = sc.nextInt();

        Booking b = bookings.remove(id);
        if (b != null) {
            b.room.isBooked = false;
            System.out.println("❌ Reservation cancelled: " + b);
        } else {
            System.out.println("⚠️ Booking ID not found!");
        }
    }

    static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("\n--- Current Bookings ---");
        for (Booking b : bookings.values()) {
            System.out.println(b);
        }
    }
}
