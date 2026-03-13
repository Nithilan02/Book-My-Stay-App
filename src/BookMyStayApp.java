/* UC6 – Booking Service for Reservation Confirmation & Room Allocation */

class BookingService {

    private RoomInventory inventory;
    private BookingQueue bookingQueue;

    // Track allocated room IDs to avoid reuse
    private Set<String> allocatedRoomIds = new HashSet<>();

    // Counter for generating unique room IDs
    private int roomCounter = 1;

    BookingService(RoomInventory inventory, BookingQueue bookingQueue) {
        this.inventory = inventory;
        this.bookingQueue = bookingQueue;
    }

    void processBookings() {

        System.out.println("\n--- Processing Booking Requests ---\n");

        while (!bookingQueue.queue.isEmpty()) {

            Reservation reservation = bookingQueue.queue.poll();
            String roomType = reservation.roomType;

            int available = inventory.getAvailability(roomType);

            if (available > 0) {

                // Generate unique room ID
                String roomId = roomType.replace(" ", "").substring(0,3).toUpperCase() + roomCounter++;

                // Record allocated room ID
                allocatedRoomIds.add(roomId);

                // Update inventory immediately
                inventory.updateAvailability(roomType, available - 1);

                System.out.println("Reservation Confirmed");
                System.out.println("Guest: " + reservation.guestName);
                System.out.println("Room Type: " + roomType);
                System.out.println("Allocated Room ID: " + roomId);
                System.out.println();

            } else {

                System.out.println("Reservation Failed for " + reservation.guestName +
                        " | Room Type: " + roomType + " (No rooms available)");
            }
        }
    }
}