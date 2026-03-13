import java.util.*;

/**
 * BookMyStayApp
 * UC1 + UC2 + UC3 + UC4 + UC5
 * Author: Nithilan
 * Version: v1.0
 */

abstract class Room {
    String roomType;
    int beds;
    int size;
    double price;

    Room(String roomType, int beds, int size, double price) {
        this.roomType = roomType;
        this.beds = beds;
        this.size = size;
        this.price = price;
    }

    void displayRoomDetails() {
        System.out.println("Room Type: " + roomType);
        System.out.println("Beds: " + beds);
        System.out.println("Size: " + size + " sq.ft");
        System.out.println("Price per night: ₹" + price);
    }
}

class SingleRoom extends Room {
    SingleRoom() {
        super("Single Room", 1, 200, 1500);
    }
}

class DoubleRoom extends Room {
    DoubleRoom() {
        super("Double Room", 2, 350, 2500);
    }
}

class SuiteRoom extends Room {
    SuiteRoom() {
        super("Suite Room", 3, 600, 5000);
    }
}

/* UC3 – Centralized Inventory */
class RoomInventory {

    private HashMap<String, Integer> inventory = new HashMap<>();

    void addRoom(String roomType, int count) {
        inventory.put(roomType, count);
    }

    int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }
}

/* UC4 – Search Service */
class SearchService {

    void searchAvailableRooms(RoomInventory inventory, Room[] rooms) {

        System.out.println("\n--- Available Rooms ---\n");

        for (Room room : rooms) {

            int available = inventory.getAvailability(room.roomType);

            if (available > 0) {
                room.displayRoomDetails();
                System.out.println("Available Rooms: " + available);
                System.out.println();
            }
        }
    }
}

/* UC5 – Reservation */
class Reservation {

    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    void displayRequest() {
        System.out.println("Guest: " + guestName + " requested " + roomType);
    }
}

/* Booking Request Queue (FIFO) */
class BookingQueue {

    Queue<Reservation> queue = new LinkedList<>();

    void addRequest(Reservation reservation) {
        queue.add(reservation);
        System.out.println("Booking request added for " + reservation.guestName);
    }

    void displayQueue() {
        System.out.println("\n--- Booking Requests Queue ---\n");

        for (Reservation r : queue) {
            r.displayRequest();
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        // UC1 – Welcome Message
        System.out.println("=================================");
        System.out.println("   Welcome to Book My Stay App   ");
        System.out.println("       Version : v1.0            ");
        System.out.println("=================================");

        // UC2 – Room Objects
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        Room[] rooms = {single, doubleRoom, suite};

        // UC3 – Inventory
        RoomInventory inventory = new RoomInventory();
        inventory.addRoom("Single Room", 5);
        inventory.addRoom("Double Room", 3);
        inventory.addRoom("Suite Room", 0);

        // UC4 – Search
        SearchService searchService = new SearchService();
        searchService.searchAvailableRooms(inventory, rooms);

        // UC5 – Booking Request Queue
        BookingQueue bookingQueue = new BookingQueue();

        Reservation r1 = new Reservation("Rahul", "Single Room");
        Reservation r2 = new Reservation("Anita", "Double Room");
        Reservation r3 = new Reservation("Karan", "Suite Room");

        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);

        bookingQueue.displayQueue();
    }
}