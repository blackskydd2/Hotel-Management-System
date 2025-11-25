# Hotel Management System

A Java-based hotel management system for handling bookings, reservations, customer information, and invoicing.

## Project Structure

```
├── src/                      # Source code
│   ├── Booking.java         # Booking management
│   ├── Customer.java        # Customer data
│   ├── FileManager.java     # File operations
│   ├── HotelOperations.java # Core operations
│   ├── Invoice.java         # Invoice generation
│   ├── MainMenu.java        # Main UI
│   ├── ReservationManager.java # Reservation logic
│   └── Room.java            # Room management
├── data/                     # Data files
│   ├── bookings.txt
│   ├── customers.txt
│   ├── invoices.txt
│   └── rooms.txt
├── docs/                     # Documentation
│   ├── README.md
│   ├── DATA_STRUCTURES.md
│   ├── QUICK_START.txt
│   └── SAMPLE_DATA_GUIDE.md
└── README.md
```

## Features

- Customer management
- Room availability tracking
- Booking and reservation system
- Invoice generation
- Persistent data storage

## Getting Started

1. Compile all Java files:
   ```bash
   javac src/*.java
   ```

2. Run the application:
   ```bash
   java -cp src MainMenu
   ```

## Documentation

See `docs/` directory for detailed documentation including:
- Quick start guide
- Data structures overview
- Sample data guide
