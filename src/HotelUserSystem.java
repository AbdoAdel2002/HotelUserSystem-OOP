import java.util.*;

public class HotelUserSystem {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Room> rooms = new ArrayList<>();
    static Booking currentBooking = null;

    public static void main(String[] args) {

        rooms.add(new Room(101, 100));
        rooms.add(new Room(102, 120));
        rooms.add(new Room(103, 150));

        System.out.println("Welcome to the Hotel Booking System!");

        String role = "";
        while (true) {
            System.out.println("Select Role: ");
            System.out.println("1. User");
            System.out.println("2. Receptionist");
            System.out.println("3. Admin");
            System.out.print("Your choice: ");
            int roleChoice = input.nextInt();

            input.nextLine();

            if (roleChoice == 1) {
                role = "User";
                if (isValidLogin("user", "password123", role)) {
                    break;
                }
            } else if (roleChoice == 2) {
                role = "Receptionist";
                if (isValidLogin("receptionist", "reception123", role)) {
                    break;
                }
            } else if (roleChoice == 3) {
                role = "Admin";
                if (isValidLogin("admin", "admin123", role)) {
                    break;
                }
            } else {
                System.out.println("Invalid role selection, please try again.");
            }
        }

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show Invoice");
            System.out.println("5. Exit");
            System.out.print("Your choice: ");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    showInvoice();
                    break;
                case 5:
                    System.out.println("Thank you for using the system.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static boolean isValidLogin(String username, String password, String role) {
        System.out.print("Enter your username: ");
        String enteredUsername = input.nextLine();
        System.out.print("Enter your password: ");
        String enteredPassword = input.nextLine();

        if (enteredUsername.equals(username) && enteredPassword.equals(password)) {
            System.out.println(role + " login successful.");
            return true;
        } else {
            System.out.println("Invalid username or password for " + role + ". Please try again.");
            return false;
        }
    }

    static void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        for (Room room : rooms) {
            if (room.isAvailable) {
                System.out.println(room);
            }
        }
    }

    static void bookRoom() {
        if (currentBooking != null) {
            System.out.println("You already have a booking. Cancel it first.");
            return;
        }

        input.nextLine();
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        viewAvailableRooms();
        System.out.print("Enter room number to book: ");
        int number = input.nextInt();

        Room selectedRoom = null;
        for (Room room : rooms) {
            if (room.number == number && room.isAvailable) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room not available or invalid number.");
            return;
        }

        System.out.print("Enter number of nights: ");
        int nights = input.nextInt();

        currentBooking = new Booking(name, selectedRoom, nights);
        System.out.println("Room booked successfully!");
    }

    static void cancelBooking() {
        if (currentBooking == null) {
            System.out.println("You have no booking to cancel.");
            return;
        }

        currentBooking.cancel();
        currentBooking = null;
        System.out.println("Booking cancelled successfully.");
    }

    static void showInvoice() {
        if (currentBooking == null) {
            System.out.println("No booking found.");
            return;
        }

        currentBooking.showInvoice();
    }

}

class Room {
    int number;
    boolean isAvailable;
    double price;

    Room(int number, double price) {
        this.number = number;
        this.price = price;
        this.isAvailable = true;
    }

    void book() {
        isAvailable = false;
    }

    void cancelBooking() {
        isAvailable = true;
    }

    @Override
    public String toString() {
        return "Room " + number + " | Price: $" + price + " | " + (isAvailable ? "Available" : "Booked");
    }
}

class Booking {
    String customerName;
    Room room;
    int nights;
    double total;

    Booking(String customerName, Room room, int nights) {
        this.customerName = customerName;
        this.room = room;
        this.nights = nights;
        this.total = room.price * nights;
        room.book();
    }

    void cancel() {
        room.cancelBooking();
    }

    void showInvoice() {
        System.out.println("\n--- Invoice ---");
        System.out.println("Name: " + customerName);
        System.out.println("Room Number: " + room.number);
        System.out.println("Nights: " + nights);
        System.out.println("Total: $" + total);
        System.out.println("--------------\n");
    }
}
