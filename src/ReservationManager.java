import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ReservationManager class implements HotelOperations interface
 * Manages all hotel operations including rooms, customers, bookings, and invoices
 */
public class ReservationManager implements HotelOperations {
    private List<Room> rooms;
    private List<Customer> customers;
    private List<Booking> bookings;
    private List<Invoice> invoices;
    
    private int nextRoomId = 1;
    private int nextCustomerId = 1;
    private int nextBookingId = 1;
    private int nextInvoiceId = 1;
    
    // Constructor
    public ReservationManager() {
        this.rooms = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.invoices = new ArrayList<>();
        loadAllData();
        updateNextIds();
    }
    
    // Update next IDs based on existing data
    private void updateNextIds() {
        if (!rooms.isEmpty()) {
            nextRoomId = rooms.stream().mapToInt(Room::getRoomId).max().orElse(0) + 1;
        }
        if (!customers.isEmpty()) {
            nextCustomerId = customers.stream().mapToInt(Customer::getCustomerId).max().orElse(0) + 1;
        }
        if (!bookings.isEmpty()) {
            nextBookingId = bookings.stream().mapToInt(Booking::getBookingId).max().orElse(0) + 1;
        }
        if (!invoices.isEmpty()) {
            nextInvoiceId = invoices.stream().mapToInt(Invoice::getInvoiceId).max().orElse(0) + 1;
        }
    }
    
    // ========== ROOM OPERATIONS ==========
    
    @Override
    public boolean addRoom(Room room) {
        // Check if room number already exists
        for (Room r : rooms) {
            if (r.getRoomNumber().equalsIgnoreCase(room.getRoomNumber())) {
                return false;
            }
        }
        if (room.getRoomId() == 0) {
            room.setRoomId(nextRoomId++);
        }
        rooms.add(room);
        saveAllData();
        return true;
    }
    
    @Override
    public boolean updateRoom(int roomId, String roomNumber, String roomType, double pricePerDay, boolean isAvailable) {
        Room room = getRoomById(roomId);
        if (room != null) {
            room.setRoomNumber(roomNumber);
            room.setRoomType(roomType);
            room.setPricePerDay(pricePerDay);
            room.setAvailable(isAvailable);
            saveAllData();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean removeRoom(int roomId) {
        Room room = getRoomById(roomId);
        if (room != null) {
            rooms.remove(room);
            saveAllData();
            return true;
        }
        return false;
    }
    
    @Override
    public Room getRoomById(int roomId) {
        return rooms.stream()
                .filter(r -> r.getRoomId() == roomId)
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public Room getRoomByNumber(String roomNumber) {
        return rooms.stream()
                .filter(r -> r.getRoomNumber().equalsIgnoreCase(roomNumber))
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }
    
    @Override
    public List<Room> getAvailableRooms() {
        return rooms.stream()
                .filter(Room::isAvailable)
                .collect(Collectors.toList());
    }
    
    // ========== CUSTOMER OPERATIONS ==========
    
    @Override
    public boolean addCustomer(Customer customer) {
        if (customer.getCustomerId() == 0) {
            customer.setCustomerId(nextCustomerId++);
        }
        customers.add(customer);
        saveAllData();
        return true;
    }
    
    @Override
    public Customer getCustomerById(int customerId) {
        return customers.stream()
                .filter(c -> c.getCustomerId() == customerId)
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public Customer searchCustomerByName(String name) {
        return customers.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public Customer searchCustomerByPhone(String phone) {
        return customers.stream()
                .filter(c -> c.getPhone().equals(phone))
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }
    
    // ========== BOOKING OPERATIONS ==========
    
    @Override
    public boolean isRoomAvailable(int roomId, LocalDate checkInDate, LocalDate checkOutDate) {
        Room room = getRoomById(roomId);
        if (room == null || !room.isAvailable()) {
            return false;
        }
        
        // Check if room has any overlapping bookings
        for (Booking booking : bookings) {
            if (booking.getRoomId() == roomId) {
                LocalDate bookingCheckIn = booking.getCheckInDate();
                LocalDate bookingCheckOut = booking.getCheckOutDate();
                
                // Check for date overlap
                if (!(checkOutDate.isBefore(bookingCheckIn) || checkInDate.isAfter(bookingCheckOut))) {
                    return false; // Room is booked during this period
                }
            }
        }
        return true;
    }
    
    @Override
    public boolean createBooking(int customerId, int roomId, LocalDate checkInDate, LocalDate checkOutDate) {
        // Validate dates
        if (checkInDate.isAfter(checkOutDate) || checkInDate.isBefore(LocalDate.now())) {
            return false;
        }
        
        // Check if room is available
        if (!isRoomAvailable(roomId, checkInDate, checkOutDate)) {
            return false;
        }
        
        // Get room to calculate total amount
        Room room = getRoomById(roomId);
        if (room == null) {
            return false;
        }
        
        // Calculate number of days
        long numberOfDays = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        if (numberOfDays <= 0) {
            numberOfDays = 1; // Minimum 1 day
        }
        
        // Calculate total amount
        double totalAmount = room.getPricePerDay() * numberOfDays;
        
        // Create booking
        Booking booking = new Booking(nextBookingId++, customerId, roomId, checkInDate, checkOutDate, totalAmount);
        bookings.add(booking);
        saveAllData();
        return true;
    }
    
    @Override
    public Booking getBookingById(int bookingId) {
        return bookings.stream()
                .filter(b -> b.getBookingId() == bookingId)
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }
    
    // ========== INVOICE OPERATIONS ==========
    
    @Override
    public Invoice generateInvoice(int bookingId, String paymentMode) {
        Booking booking = getBookingById(bookingId);
        if (booking == null) {
            return null;
        }
        
        // Check if invoice already exists
        Invoice existingInvoice = getInvoiceByBookingId(bookingId);
        if (existingInvoice != null) {
            return existingInvoice;
        }
        
        // Create new invoice
        Invoice invoice = new Invoice(nextInvoiceId++, bookingId, LocalDate.now(), paymentMode, booking.getTotalAmount());
        invoices.add(invoice);
        saveAllData();
        return invoice;
    }
    
    @Override
    public Invoice getInvoiceByBookingId(int bookingId) {
        return invoices.stream()
                .filter(i -> i.getBookingId() == bookingId)
                .findFirst()
                .orElse(null);
    }
    
    // ========== FILE OPERATIONS ==========
    
    @Override
    public void saveAllData() {
        FileManager.saveRooms(rooms);
        FileManager.saveCustomers(customers);
        FileManager.saveBookings(bookings);
        FileManager.saveInvoices(invoices);
    }
    
    @Override
    public void loadAllData() {
        rooms = FileManager.loadRooms();
        customers = FileManager.loadCustomers();
        bookings = FileManager.loadBookings();
        invoices = FileManager.loadInvoices();
    }
}

