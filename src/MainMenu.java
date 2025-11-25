import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * MainMenu class provides console-based user interface for the Hotel Reservation System
 */
public class MainMenu {
    private static ReservationManager manager;
    private static Scanner scanner;
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    public static void main(String[] args) {
        manager = new ReservationManager();
        scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("   HOTEL RESERVATION SYSTEM");
        System.out.println("========================================\n");
        
        // Main menu loop
        while (true) {
            showMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    roomManagementMenu();
                    break;
                case 2:
                    customerManagementMenu();
                    break;
                case 3:
                    bookingManagementMenu();
                    break;
                case 4:
                    invoiceManagementMenu();
                    break;
                case 5:
                    searchMenu();
                    break;
                case 6:
                    System.out.println("\nThank you for using Hotel Reservation System!");
                    System.out.println("All data has been saved.");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Room Management");
        System.out.println("2. Customer Management");
        System.out.println("3. Booking Management");
        System.out.println("4. Invoice Management");
        System.out.println("5. Search");
        System.out.println("6. Exit");
        System.out.println("===============================");
    }
    
    // ========== ROOM MANAGEMENT MENU ==========
    
    private static void roomManagementMenu() {
        while (true) {
            System.out.println("\n========== ROOM MANAGEMENT ==========");
            System.out.println("1. Add New Room");
            System.out.println("2. Update Room");
            System.out.println("3. Remove Room");
            System.out.println("4. View All Rooms");
            System.out.println("5. View Available Rooms");
            System.out.println("6. Back to Main Menu");
            System.out.println("======================================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addRoom();
                    break;
                case 2:
                    updateRoom();
                    break;
                case 3:
                    removeRoom();
                    break;
                case 4:
                    viewAllRooms();
                    break;
                case 5:
                    viewAvailableRooms();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void addRoom() {
        System.out.println("\n--- Add New Room ---");
        String roomNumber = getStringInput("Enter Room Number: ");
        
        // Check if room number already exists
        if (manager.getRoomByNumber(roomNumber) != null) {
            System.out.println("Room number already exists!");
            return;
        }
        
        System.out.println("Room Types: Single, Double, Deluxe");
        String roomType = getStringInput("Enter Room Type: ");
        double pricePerDay = getDoubleInput("Enter Price Per Day: ");
        boolean isAvailable = true;
        
        Room room = new Room(0, roomNumber, roomType, pricePerDay, isAvailable);
        if (manager.addRoom(room)) {
            System.out.println("\n✓ Room added successfully!");
            System.out.println("Room ID: " + room.getRoomId());
        } else {
            System.out.println("\n✗ Failed to add room!");
        }
    }
    
    private static void updateRoom() {
        System.out.println("\n--- Update Room ---");
        int roomId = getIntInput("Enter Room ID to update: ");
        Room room = manager.getRoomById(roomId);
        
        if (room == null) {
            System.out.println("Room not found!");
            return;
        }
        
        System.out.println("Current Room Details:");
        System.out.println(room);
        
        String roomNumber = getStringInput("Enter new Room Number (or press Enter to keep current): ");
        if (roomNumber.isEmpty()) {
            roomNumber = room.getRoomNumber();
        }
        
        String roomType = getStringInput("Enter new Room Type (or press Enter to keep current): ");
        if (roomType.isEmpty()) {
            roomType = room.getRoomType();
        }
        
        String priceInput = getStringInput("Enter new Price Per Day (or press Enter to keep current): ");
        double pricePerDay = priceInput.isEmpty() ? room.getPricePerDay() : Double.parseDouble(priceInput);
        
        String availableInput = getStringInput("Is room available? (true/false, or press Enter to keep current): ");
        boolean isAvailable = availableInput.isEmpty() ? room.isAvailable() : Boolean.parseBoolean(availableInput);
        
        if (manager.updateRoom(roomId, roomNumber, roomType, pricePerDay, isAvailable)) {
            System.out.println("\n✓ Room updated successfully!");
        } else {
            System.out.println("\n✗ Failed to update room!");
        }
    }
    
    private static void removeRoom() {
        System.out.println("\n--- Remove Room ---");
        int roomId = getIntInput("Enter Room ID to remove: ");
        
        if (manager.removeRoom(roomId)) {
            System.out.println("\n✓ Room removed successfully!");
        } else {
            System.out.println("\n✗ Room not found or could not be removed!");
        }
    }
    
    private static void viewAllRooms() {
        System.out.println("\n--- All Rooms ---");
        List<Room> rooms = manager.getAllRooms();
        
        if (rooms.isEmpty()) {
            System.out.println("No rooms found!");
        } else {
            System.out.println(String.format("%-8s %-12s %-10s %-15s %-10s", 
                    "Room ID", "Room Number", "Type", "Price/Day", "Available"));
            System.out.println("------------------------------------------------------------");
            for (Room room : rooms) {
                System.out.println(String.format("%-8d %-12s %-10s Rs.%-12.2f %-10s",
                        room.getRoomId(), room.getRoomNumber(), room.getRoomType(),
                        room.getPricePerDay(), room.isAvailable() ? "Yes" : "No"));
            }
        }
    }
    
    private static void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        List<Room> rooms = manager.getAvailableRooms();
        
        if (rooms.isEmpty()) {
            System.out.println("No available rooms!");
        } else {
            System.out.println(String.format("%-8s %-12s %-10s %-15s", 
                    "Room ID", "Room Number", "Type", "Price/Day"));
            System.out.println("------------------------------------------------");
            for (Room room : rooms) {
                System.out.println(String.format("%-8d %-12s %-10s Rs.%-12.2f",
                        room.getRoomId(), room.getRoomNumber(), room.getRoomType(), room.getPricePerDay()));
            }
        }
    }
    
    // ========== CUSTOMER MANAGEMENT MENU ==========
    
    private static void customerManagementMenu() {
        while (true) {
            System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
            System.out.println("1. Add New Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Back to Main Menu");
            System.out.println("==========================================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addCustomer();
                    break;
                case 2:
                    viewAllCustomers();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void addCustomer() {
        System.out.println("\n--- Add New Customer ---");
        String name = getStringInput("Enter Customer Name: ");
        String phone = getStringInput("Enter Phone Number: ");
        String idProof = getStringInput("Enter ID Proof (Aadhar/Passport/PAN): ");
        
        Customer customer = new Customer(0, name, phone, idProof);
        if (manager.addCustomer(customer)) {
            System.out.println("\n✓ Customer added successfully!");
            System.out.println("Customer ID: " + customer.getCustomerId());
        } else {
            System.out.println("\n✗ Failed to add customer!");
        }
    }
    
    private static void viewAllCustomers() {
        System.out.println("\n--- All Customers ---");
        List<Customer> customers = manager.getAllCustomers();
        
        if (customers.isEmpty()) {
            System.out.println("No customers found!");
        } else {
            System.out.println(String.format("%-12s %-20s %-15s %-20s", 
                    "Customer ID", "Name", "Phone", "ID Proof"));
            System.out.println("----------------------------------------------------------------");
            for (Customer customer : customers) {
                System.out.println(String.format("%-12d %-20s %-15s %-20s",
                        customer.getCustomerId(), customer.getName(), 
                        customer.getPhone(), customer.getIdProof()));
            }
        }
    }
    
    // ========== BOOKING MANAGEMENT MENU ==========
    
    private static void bookingManagementMenu() {
        while (true) {
            System.out.println("\n========== BOOKING MANAGEMENT ==========");
            System.out.println("1. Create New Booking");
            System.out.println("2. View All Bookings");
            System.out.println("3. Check Room Availability");
            System.out.println("4. Back to Main Menu");
            System.out.println("=========================================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    createBooking();
                    break;
                case 2:
                    viewAllBookings();
                    break;
                case 3:
                    checkRoomAvailability();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void createBooking() {
        System.out.println("\n--- Create New Booking ---");
        
        // Get customer
        int customerId = getIntInput("Enter Customer ID: ");
        Customer customer = manager.getCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found! Please add customer first.");
            return;
        }
        
        // Show available rooms
        System.out.println("\nAvailable Rooms:");
        viewAvailableRooms();
        
        // Get room
        int roomId = getIntInput("\nEnter Room ID to book: ");
        Room room = manager.getRoomById(roomId);
        if (room == null) {
            System.out.println("Room not found!");
            return;
        }
        
        // Get dates
        System.out.println("Enter dates in format: yyyy-MM-dd");
        LocalDate checkInDate = getDateInput("Enter Check-in Date: ");
        LocalDate checkOutDate = getDateInput("Enter Check-out Date: ");
        
        if (checkInDate == null || checkOutDate == null) {
            System.out.println("Invalid date format!");
            return;
        }
        
        // Check availability
        if (!manager.isRoomAvailable(roomId, checkInDate, checkOutDate)) {
            System.out.println("\n✗ Room is not available for the selected dates!");
            return;
        }
        
        // Create booking
        if (manager.createBooking(customerId, roomId, checkInDate, checkOutDate)) {
            Booking booking = manager.getAllBookings().get(manager.getAllBookings().size() - 1);
            System.out.println("\n✓ Booking Successful!");
            System.out.println("========================================");
            System.out.println("Booking ID: " + booking.getBookingId());
            System.out.println("Customer: " + customer.getName());
            System.out.println("Room: " + room.getRoomNumber() + " (" + room.getRoomType() + ")");
            System.out.println("Check-in: " + checkInDate.format(dateFormatter));
            System.out.println("Check-out: " + checkOutDate.format(dateFormatter));
            System.out.println("Total Amount: Rs. " + booking.getTotalAmount());
            System.out.println("========================================");
        } else {
            System.out.println("\n✗ Failed to create booking!");
        }
    }
    
    private static void viewAllBookings() {
        System.out.println("\n--- All Bookings ---");
        List<Booking> bookings = manager.getAllBookings();
        
        if (bookings.isEmpty()) {
            System.out.println("No bookings found!");
        } else {
            for (Booking booking : bookings) {
                Customer customer = manager.getCustomerById(booking.getCustomerId());
                Room room = manager.getRoomById(booking.getRoomId());
                System.out.println("\n" + booking);
                if (customer != null) {
                    System.out.println("  Customer: " + customer.getName());
                }
                if (room != null) {
                    System.out.println("  Room: " + room.getRoomNumber() + " (" + room.getRoomType() + ")");
                }
            }
        }
    }
    
    private static void checkRoomAvailability() {
        System.out.println("\n--- Check Room Availability ---");
        int roomId = getIntInput("Enter Room ID: ");
        Room room = manager.getRoomById(roomId);
        
        if (room == null) {
            System.out.println("Room not found!");
            return;
        }
        
        System.out.println("Enter dates in format: yyyy-MM-dd");
        LocalDate checkInDate = getDateInput("Enter Check-in Date: ");
        LocalDate checkOutDate = getDateInput("Enter Check-out Date: ");
        
        if (checkInDate == null || checkOutDate == null) {
            System.out.println("Invalid date format!");
            return;
        }
        
        if (manager.isRoomAvailable(roomId, checkInDate, checkOutDate)) {
            System.out.println("\n✓ Room is available for the selected dates!");
        } else {
            System.out.println("\n✗ Room is not available for the selected dates!");
        }
    }
    
    // ========== INVOICE MANAGEMENT MENU ==========
    
    private static void invoiceManagementMenu() {
        while (true) {
            System.out.println("\n========== INVOICE MANAGEMENT ==========");
            System.out.println("1. Generate Invoice");
            System.out.println("2. View Invoice");
            System.out.println("3. Back to Main Menu");
            System.out.println("=========================================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    generateInvoice();
                    break;
                case 2:
                    viewInvoice();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void generateInvoice() {
        System.out.println("\n--- Generate Invoice ---");
        int bookingId = getIntInput("Enter Booking ID: ");
        
        Booking booking = manager.getBookingById(bookingId);
        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }
        
        System.out.println("Payment Modes: Cash, UPI, Card");
        String paymentMode = getStringInput("Enter Payment Mode: ");
        
        Invoice invoice = manager.generateInvoice(bookingId, paymentMode);
        if (invoice != null) {
            displayInvoice(invoice, booking);
        } else {
            System.out.println("\n✗ Failed to generate invoice!");
        }
    }
    
    private static void viewInvoice() {
        System.out.println("\n--- View Invoice ---");
        int bookingId = getIntInput("Enter Booking ID: ");
        
        Invoice invoice = manager.getInvoiceByBookingId(bookingId);
        if (invoice == null) {
            System.out.println("Invoice not found!");
            return;
        }
        
        Booking booking = manager.getBookingById(bookingId);
        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }
        
        displayInvoice(invoice, booking);
    }
    
    private static void displayInvoice(Invoice invoice, Booking booking) {
        Customer customer = manager.getCustomerById(booking.getCustomerId());
        Room room = manager.getRoomById(booking.getRoomId());
        
        System.out.println("\n========================================");
        System.out.println("         HOTEL INVOICE");
        System.out.println("========================================");
        System.out.println("Invoice ID: " + invoice.getInvoiceId());
        System.out.println("Booking ID: " + invoice.getBookingId());
        if (customer != null) {
            System.out.println("Customer: " + customer.getName());
            System.out.println("Phone: " + customer.getPhone());
        }
        if (room != null) {
            System.out.println("Room Number: " + room.getRoomNumber());
            System.out.println("Room Type: " + room.getRoomType());
        }
        long days = java.time.temporal.ChronoUnit.DAYS.between(booking.getCheckInDate(), booking.getCheckOutDate());
        System.out.println("Stay: " + days + " day(s)");
        System.out.println("Check-in: " + booking.getCheckInDate().format(dateFormatter));
        System.out.println("Check-out: " + booking.getCheckOutDate().format(dateFormatter));
        System.out.println("Total Amount: Rs. " + invoice.getAmountPaid());
        System.out.println("Payment Mode: " + invoice.getPaymentMode());
        System.out.println("Payment Date: " + invoice.getPaymentDate().format(dateFormatter));
        System.out.println("========================================");
    }
    
    // ========== SEARCH MENU ==========
    
    private static void searchMenu() {
        while (true) {
            System.out.println("\n========== SEARCH ==========");
            System.out.println("1. Search Booking by ID");
            System.out.println("2. Search Room by Number");
            System.out.println("3. Search Customer by Name");
            System.out.println("4. Search Customer by Phone");
            System.out.println("5. Back to Main Menu");
            System.out.println("============================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    searchBookingById();
                    break;
                case 2:
                    searchRoomByNumber();
                    break;
                case 3:
                    searchCustomerByName();
                    break;
                case 4:
                    searchCustomerByPhone();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void searchBookingById() {
        System.out.println("\n--- Search Booking by ID ---");
        int bookingId = getIntInput("Enter Booking ID: ");
        
        Booking booking = manager.getBookingById(bookingId);
        if (booking != null) {
            Customer customer = manager.getCustomerById(booking.getCustomerId());
            Room room = manager.getRoomById(booking.getRoomId());
            System.out.println("\n" + booking);
            if (customer != null) {
                System.out.println("Customer: " + customer.getName());
            }
            if (room != null) {
                System.out.println("Room: " + room.getRoomNumber() + " (" + room.getRoomType() + ")");
            }
        } else {
            System.out.println("Booking not found!");
        }
    }
    
    private static void searchRoomByNumber() {
        System.out.println("\n--- Search Room by Number ---");
        String roomNumber = getStringInput("Enter Room Number: ");
        
        Room room = manager.getRoomByNumber(roomNumber);
        if (room != null) {
            System.out.println("\n" + room);
        } else {
            System.out.println("Room not found!");
        }
    }
    
    private static void searchCustomerByName() {
        System.out.println("\n--- Search Customer by Name ---");
        String name = getStringInput("Enter Customer Name: ");
        
        Customer customer = manager.searchCustomerByName(name);
        if (customer != null) {
            System.out.println("\n" + customer);
        } else {
            System.out.println("Customer not found!");
        }
    }
    
    private static void searchCustomerByPhone() {
        System.out.println("\n--- Search Customer by Phone ---");
        String phone = getStringInput("Enter Phone Number: ");
        
        Customer customer = manager.searchCustomerByPhone(phone);
        if (customer != null) {
            System.out.println("\n" + customer);
        } else {
            System.out.println("Customer not found!");
        }
    }
    
    // ========== HELPER METHODS ==========
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
            return getIntInput(prompt);
        }
    }
    
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
            return getDoubleInput(prompt);
        }
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static LocalDate getDateInput(String prompt) {
        System.out.print(prompt);
        try {
            String dateStr = scanner.nextLine().trim();
            return LocalDate.parse(dateStr, dateFormatter);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format! Please use yyyy-MM-dd");
            return null;
        }
    }
}

