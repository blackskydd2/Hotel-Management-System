# Hotel Reservation System - Core Java

A comprehensive console-based Hotel Reservation System built with Core Java, implementing Object-Oriented Programming principles, Interfaces, Collections, and File Handling.

## Features

### Room Management
- Add new rooms with room number, type, and price
- Update room details (price, type, availability)
- Remove rooms
- View all rooms
- View available rooms only

### Customer Management
- Add customer details (name, phone, ID proof)
- Auto-generate customer IDs
- Search customers by name or phone
- View all customers

### Booking Management
- Create new bookings with check-in/check-out dates
- Automatic availability checking before booking
- Calculate total amount based on room price and number of days
- View all bookings
- Check room availability for specific dates

### Invoice Generation
- Auto-generate invoices after booking
- Include booking ID, customer details, room details, and amount
- Support multiple payment modes (Cash, UPI, Card)
- View and display invoices

### File-based Data Persistence
- All data is automatically saved to text files in `data/` folder:
  - `data/rooms.txt` - Room information
  - `data/customers.txt` - Customer information
  - `data/bookings.txt` - Booking information
  - `data/invoices.txt` - Invoice information
- Data is loaded automatically when the system starts
- Data persists across application runs
- Sample data is included for easy testing

### Search Features
- Search booking by booking ID
- Search room by room number
- Search customer by name or phone number

## Project Structure

```
Hotel/
├── src/                    # Source Code (Java Files)
│   ├── Room.java          # Room entity class
│   ├── Customer.java      # Customer entity class
│   ├── Booking.java        # Booking entity class
│   ├── Invoice.java        # Invoice entity class
│   ├── HotelOperations.java # Interface defining all operations
│   ├── FileManager.java    # File I/O operations
│   ├── ReservationManager.java # Main business logic implementation
│   └── MainMenu.java       # Console UI and main entry point
│
├── data/                   # Data Files (Text Files)
│   ├── rooms.txt          # Room data
│   ├── customers.txt      # Customer data
│   ├── bookings.txt       # Booking data
│   └── invoices.txt       # Invoice data
│
└── docs/                   # Documentation
    ├── README.md          # This file
    ├── DATA_STRUCTURES.md  # Data structures used
    ├── SAMPLE_DATA_GUIDE.md # Sample data guide
    └── QUICK_START.txt    # Quick reference
```

## How to Compile and Run

### Prerequisites
- Java JDK 8 or higher
- Any text editor or IDE (Eclipse, IntelliJ IDEA, VS Code, etc.)

### Compilation

1. Open terminal/command prompt in the project directory
2. Navigate to src folder:
   ```bash
   cd src
   ```
3. Compile all Java files:
   ```bash
   javac *.java
   ```

### Execution

Run the main class (from src folder):
```bash
java MainMenu
```

**Note:** The system automatically creates the `data/` folder if it doesn't exist.

## Usage Guide

### Starting the System

When you run the application, you'll see the main menu:

```
========================================
   HOTEL RESERVATION SYSTEM
========================================

========== MAIN MENU ==========
1. Room Management
2. Customer Management
3. Booking Management
4. Invoice Management
5. Search
6. Exit
===============================
```

### Typical Workflow

1. **Add Rooms First**
   - Go to Room Management → Add New Room
   - Enter room number, type (Single/Double/Deluxe), and price per day

2. **Add Customers**
   - Go to Customer Management → Add New Customer
   - Enter customer name, phone, and ID proof

3. **Create Bookings**
   - Go to Booking Management → Create New Booking
   - Select customer ID and room ID
   - Enter check-in and check-out dates (format: yyyy-MM-dd)
   - System automatically calculates total amount

4. **Generate Invoices**
   - Go to Invoice Management → Generate Invoice
   - Enter booking ID and payment mode
   - Invoice is automatically generated and displayed

5. **Search Features**
   - Use Search menu to find bookings, rooms, or customers

## Example Output

### Booking Successful
```
✓ Booking Successful!
========================================
Booking ID: 1023
Customer: Rohan Patil
Room: 204 (Deluxe)
Check-in: 2025-02-10
Check-out: 2025-02-13
Total Amount: Rs. 4500.0
========================================
```

### Invoice Example
```
========================================
         HOTEL INVOICE
========================================
Invoice ID: 501
Booking ID: 1023
Customer: Rohan Patil
Phone: 9876543210
Room Number: 204
Room Type: Deluxe
Stay: 3 day(s)
Check-in: 2025-02-10
Check-out: 2025-02-13
Total Amount: Rs. 4500.0
Payment Mode: UPI
Payment Date: 2025-02-10
========================================
```

## Data Storage Format

All data is stored in pipe-delimited text files:

- **rooms.txt**: `roomId|roomNumber|roomType|pricePerDay|isAvailable`
- **customers.txt**: `customerId|name|phone|idProof`
- **bookings.txt**: `bookingId|customerId|roomId|checkInDate|checkOutDate|totalAmount`
- **invoices.txt**: `invoiceId|bookingId|paymentDate|paymentMode|amountPaid`

## Key Features Implementation

- **OOP Principles**: Classes, encapsulation, inheritance concepts
- **Interfaces**: `HotelOperations` interface defines contract
- **Collections**: Uses `ArrayList` for data storage
- **File Handling**: Text file-based persistence
- **Date Handling**: Uses `LocalDate` for date operations
- **Input Validation**: Date format validation, number validation
- **Error Handling**: Try-catch blocks for file operations

## System Requirements

- **Operating System**: Windows, Linux, or macOS
- **Java Version**: JDK 8 or higher
- **Memory**: Minimal (console-based application)
- **Storage**: Text files for data persistence

## Notes

- Date format must be: `yyyy-MM-dd` (e.g., 2025-02-10)
- Room numbers must be unique
- System automatically checks room availability before booking
- All data is saved automatically after each operation
- Data persists even after application closes

## Future Enhancements (Optional)

- Database integration (JDBC)
- GUI implementation (Swing/JavaFX)
- Email notifications
- Advanced reporting
- Multi-user support with authentication
- Room cancellation feature
- Payment tracking

## Author

Developed as a Core Java project demonstrating OOP, Collections, Interfaces, and File Handling concepts.

---

**Happy Booking! 🏨**

