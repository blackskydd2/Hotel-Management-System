import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * FileManager class handles all file I/O operations for persistence
 */
public class FileManager {
    private static final String DATA_DIR = "data/";
    private static final String ROOMS_FILE = DATA_DIR + "rooms.txt";
    private static final String CUSTOMERS_FILE = DATA_DIR + "customers.txt";
    private static final String BOOKINGS_FILE = DATA_DIR + "bookings.txt";
    private static final String INVOICES_FILE = DATA_DIR + "invoices.txt";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    // Ensure data directory exists
    static {
        File dataDir = new File(DATA_DIR);
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
    }
    
    // Save Rooms to file
    public static void saveRooms(List<Room> rooms) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ROOMS_FILE))) {
            for (Room room : rooms) {
                writer.println(String.format("%d|%s|%s|%.2f|%s",
                        room.getRoomId(),
                        room.getRoomNumber(),
                        room.getRoomType(),
                        room.getPricePerDay(),
                        room.isAvailable()));
            }
        } catch (IOException e) {
            System.err.println("Error saving rooms: " + e.getMessage());
        }
    }
    
    // Load Rooms from file
    public static List<Room> loadRooms() {
        List<Room> rooms = new ArrayList<>();
        File file = new File(ROOMS_FILE);
        if (!file.exists()) {
            return rooms;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(ROOMS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null && !line.trim().isEmpty()) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    int roomId = Integer.parseInt(parts[0]);
                    String roomNumber = parts[1];
                    String roomType = parts[2];
                    double pricePerDay = Double.parseDouble(parts[3]);
                    boolean isAvailable = Boolean.parseBoolean(parts[4]);
                    rooms.add(new Room(roomId, roomNumber, roomType, pricePerDay, isAvailable));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading rooms: " + e.getMessage());
        }
        return rooms;
    }
    
    // Save Customers to file
    public static void saveCustomers(List<Customer> customers) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CUSTOMERS_FILE))) {
            for (Customer customer : customers) {
                writer.println(String.format("%d|%s|%s|%s",
                        customer.getCustomerId(),
                        customer.getName(),
                        customer.getPhone(),
                        customer.getIdProof()));
            }
        } catch (IOException e) {
            System.err.println("Error saving customers: " + e.getMessage());
        }
    }
    
    // Load Customers from file
    public static List<Customer> loadCustomers() {
        List<Customer> customers = new ArrayList<>();
        File file = new File(CUSTOMERS_FILE);
        if (!file.exists()) {
            return customers;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null && !line.trim().isEmpty()) {
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    int customerId = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String phone = parts[2];
                    String idProof = parts[3];
                    customers.add(new Customer(customerId, name, phone, idProof));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading customers: " + e.getMessage());
        }
        return customers;
    }
    
    // Save Bookings to file
    public static void saveBookings(List<Booking> bookings) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BOOKINGS_FILE))) {
            for (Booking booking : bookings) {
                writer.println(String.format("%d|%d|%d|%s|%s|%.2f",
                        booking.getBookingId(),
                        booking.getCustomerId(),
                        booking.getRoomId(),
                        booking.getCheckInDate().format(DATE_FORMATTER),
                        booking.getCheckOutDate().format(DATE_FORMATTER),
                        booking.getTotalAmount()));
            }
        } catch (IOException e) {
            System.err.println("Error saving bookings: " + e.getMessage());
        }
    }
    
    // Load Bookings from file
    public static List<Booking> loadBookings() {
        List<Booking> bookings = new ArrayList<>();
        File file = new File(BOOKINGS_FILE);
        if (!file.exists()) {
            return bookings;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(BOOKINGS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null && !line.trim().isEmpty()) {
                String[] parts = line.split("\\|");
                if (parts.length == 6) {
                    int bookingId = Integer.parseInt(parts[0]);
                    int customerId = Integer.parseInt(parts[1]);
                    int roomId = Integer.parseInt(parts[2]);
                    LocalDate checkInDate = LocalDate.parse(parts[3], DATE_FORMATTER);
                    LocalDate checkOutDate = LocalDate.parse(parts[4], DATE_FORMATTER);
                    double totalAmount = Double.parseDouble(parts[5]);
                    bookings.add(new Booking(bookingId, customerId, roomId, checkInDate, checkOutDate, totalAmount));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading bookings: " + e.getMessage());
        }
        return bookings;
    }
    
    // Save Invoices to file
    public static void saveInvoices(List<Invoice> invoices) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(INVOICES_FILE))) {
            for (Invoice invoice : invoices) {
                writer.println(String.format("%d|%d|%s|%s|%.2f",
                        invoice.getInvoiceId(),
                        invoice.getBookingId(),
                        invoice.getPaymentDate().format(DATE_FORMATTER),
                        invoice.getPaymentMode(),
                        invoice.getAmountPaid()));
            }
        } catch (IOException e) {
            System.err.println("Error saving invoices: " + e.getMessage());
        }
    }
    
    // Load Invoices from file
    public static List<Invoice> loadInvoices() {
        List<Invoice> invoices = new ArrayList<>();
        File file = new File(INVOICES_FILE);
        if (!file.exists()) {
            return invoices;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(INVOICES_FILE))) {
            String line;
            while ((line = reader.readLine()) != null && !line.trim().isEmpty()) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    int invoiceId = Integer.parseInt(parts[0]);
                    int bookingId = Integer.parseInt(parts[1]);
                    LocalDate paymentDate = LocalDate.parse(parts[2], DATE_FORMATTER);
                    String paymentMode = parts[3];
                    double amountPaid = Double.parseDouble(parts[4]);
                    invoices.add(new Invoice(invoiceId, bookingId, paymentDate, paymentMode, amountPaid));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading invoices: " + e.getMessage());
        }
        return invoices;
    }
}

