import java.time.LocalDate;
import java.util.List;

/**
 * Interface defining all hotel operations
 */
public interface HotelOperations {
    
    // Room Operations
    boolean addRoom(Room room);
    boolean updateRoom(int roomId, String roomNumber, String roomType, double pricePerDay, boolean isAvailable);
    boolean removeRoom(int roomId);
    Room getRoomById(int roomId);
    Room getRoomByNumber(String roomNumber);
    List<Room> getAllRooms();
    List<Room> getAvailableRooms();
    
    // Customer Operations
    boolean addCustomer(Customer customer);
    Customer getCustomerById(int customerId);
    Customer searchCustomerByName(String name);
    Customer searchCustomerByPhone(String phone);
    List<Customer> getAllCustomers();
    
    // Booking Operations
    boolean createBooking(int customerId, int roomId, LocalDate checkInDate, LocalDate checkOutDate);
    Booking getBookingById(int bookingId);
    List<Booking> getAllBookings();
    boolean isRoomAvailable(int roomId, LocalDate checkInDate, LocalDate checkOutDate);
    
    // Invoice Operations
    Invoice generateInvoice(int bookingId, String paymentMode);
    Invoice getInvoiceByBookingId(int bookingId);
    
    // Save and Load Operations
    void saveAllData();
    void loadAllData();
}

