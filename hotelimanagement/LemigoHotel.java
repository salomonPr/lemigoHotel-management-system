package hotelimanagement;


    import java.util.Scanner;

    // Abstract Class
    abstract class HotelService {
        protected String guestId;
        protected String guestName;
        protected String roomType; // "STANDARD", "DELUXE", "SUITE"
        protected int stayDays;
        protected String roomStatus; // "AVAILABLE", "OCCUPIED"

        public HotelService(String guestId, String guestName, String roomType, int stayDays, String roomStatus) {
            this.guestId = guestId;
            this.guestName = guestName;
            this.roomType = roomType.toUpperCase();
            this.stayDays = stayDays;
            this.roomStatus = roomStatus.toUpperCase();
        }

        public abstract void bookRoom();
        public abstract void checkoutGuest();
        public abstract void generateBill();

        // Getters
        public String getGuestId() { return guestId; }
        public String getGuestName() { return guestName; }
        public String getRoomType() { return roomType; }
        public int getStayDays() { return stayDays; }
        public String getRoomStatus() { return roomStatus; }

        // Setters
        public void setRoomStatus(String roomStatus) {
            this.roomStatus = roomStatus.toUpperCase();
        }
    }

    // RoomBooking Class
    class RoomBooking extends HotelService {

        public RoomBooking(String guestId, String guestName, String roomType, int stayDays, String roomStatus) {
            super(guestId, guestName, roomType, stayDays, roomStatus);
        }

        @Override
        public void bookRoom() {
            if (stayDays < 1 || stayDays > 30) {
                System.out.println("❌ Booking failed: Stay duration must be between 1 and 30 days.");
                return;
            }
            if (!roomStatus.equals("AVAILABLE")) {
                System.out.println("❌ Booking failed: Room is not available.");
                return;
            }

            setRoomStatus("OCCUPIED");
            System.out.println("✅ Booking confirmed for " + guestName + " (" + guestId + "). Room Type: " + roomType);
        }

        @Override
        public void checkoutGuest() {
            // Not applicable
        }

        @Override
        public void generateBill() {
            // Not applicable
        }
    }

    // GuestCheckout Class
    class GuestCheckout extends HotelService {

        public GuestCheckout(String guestId, String guestName, String roomType, int stayDays, String roomStatus) {
            super(guestId, guestName, roomType, stayDays, roomStatus);
        }

        @Override
        public void bookRoom() {
            // Not applicable
        }

        @Override
        public void checkoutGuest() {
            if (roomStatus.equals("OCCUPIED")) {
                setRoomStatus("AVAILABLE");
                System.out.println("✅ Guest " + guestName + " (" + guestId + ") has successfully checked out.");
            } else {
                System.out.println("❌ Checkout failed: Room is already available.");
            }
        }

        @Override
        public void generateBill() {
            // Not applicable
        }
    }

    // Billing Class
    class Billing extends HotelService {

        public Billing(String guestId, String guestName, String roomType, int stayDays, String roomStatus) {
            super(guestId, guestName, roomType, stayDays, roomStatus);
        }

        @Override
        public void bookRoom() {
            // Not applicable
        }

        @Override
        public void checkoutGuest() {
            // Not applicable
        }

        @Override
        public void generateBill() {
            int ratePerNight = 0;
            switch (roomType) {
                case "STANDARD":
                    ratePerNight = 50000;
                    break;
                case "DELUXE":
                    ratePerNight = 80000;
                    break;
                case "SUITE":
                    ratePerNight = 120000;
                    break;
                default:
                    System.out.println("❌ Invalid room type.");
                    return;
            }

            int totalCost = ratePerNight * stayDays;

            System.out.println("\n📄 --- Billing Information ---");
            System.out.println("Guest Name: " + guestName);
            System.out.println("Guest ID: " + guestId);
            System.out.println("Room Type: " + roomType);
            System.out.println("Stay Duration: " + stayDays + " night(s)");
            System.out.println("Total Bill: " + String.format("%,d", totalCost) + " RWF");
        }
    }

    // Main Class
    public class LemigoHotel {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input guest details
            System.out.print("Enter Guest ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Guest Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Room Type (STANDARD / DELUXE / SUITE): ");
            String type = sc.nextLine();

            System.out.print("Enter Number of Stay Days: ");
            int days = sc.nextInt();
            sc.nextLine(); // Consume newline

            System.out.print("Enter Initial Room Status (AVAILABLE / OCCUPIED): ");
            String status = sc.nextLine();

            // Booking
            RoomBooking booking = new RoomBooking(id, name, type, days, status);
            booking.bookRoom();

            // Checkout
            GuestCheckout checkout = new GuestCheckout(id, name, type, days, booking.getRoomStatus());
            checkout.checkoutGuest();

            // Billing
            Billing billing = new Billing(id, name, type, days, checkout.getRoomStatus());
            billing.generateBill();

            sc.close();
        }
    }


