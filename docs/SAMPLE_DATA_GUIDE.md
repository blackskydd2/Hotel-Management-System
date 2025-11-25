# Sample Data Guide - Hotel Reservation System

This document explains the sample data provided to help you understand and test the system easily.

## 📁 Sample Data Files

The project includes pre-populated sample data files:

1. **rooms.txt** - 8 sample rooms
2. **customers.txt** - 5 sample customers
3. **bookings.txt** - 3 sample bookings
4. **invoices.txt** - 3 sample invoices

---

## 🏨 Sample Rooms Data (rooms.txt)

| Room ID | Room Number | Type | Price/Day | Available |
|---------|-------------|------|-----------|-----------|
| 1 | 101 | Single | Rs. 1500 | Yes |
| 2 | 102 | Single | Rs. 1500 | Yes |
| 3 | 201 | Double | Rs. 2500 | Yes |
| 4 | 202 | Double | Rs. 2500 | Yes |
| 5 | 301 | Deluxe | Rs. 3500 | Yes |
| 6 | 302 | Deluxe | Rs. 3500 | Yes |
| 7 | 103 | Single | Rs. 1500 | No (Booked) |
| 8 | 203 | Double | Rs. 2500 | Yes |

**Total Rooms:** 8
- **Single Rooms:** 3 (101, 102, 103)
- **Double Rooms:** 3 (201, 202, 203)
- **Deluxe Rooms:** 2 (301, 302)

---

## 👥 Sample Customers Data (customers.txt)

| Customer ID | Name | Phone | ID Proof |
|-------------|------|-------|----------|
| 1 | Rohan Patil | 9876543210 | Aadhar: 1234-5678-9012 |
| 2 | Priya Sharma | 9876543211 | Passport: AB123456 |
| 3 | Amit Kumar | 9876543212 | PAN: ABCDE1234F |
| 4 | Sneha Desai | 9876543213 | Aadhar: 2345-6789-0123 |
| 5 | Rajesh Singh | 9876543214 | Passport: CD789012 |

**Total Customers:** 5

---

## 📅 Sample Bookings Data (bookings.txt)

| Booking ID | Customer ID | Room ID | Check-in | Check-out | Total Amount |
|------------|-------------|---------|----------|-----------|--------------|
| 1 | 1 (Rohan) | 1 (Room 101) | 2025-02-10 | 2025-02-13 | Rs. 4500 |
| 2 | 2 (Priya) | 3 (Room 201) | 2025-02-15 | 2025-02-17 | Rs. 5000 |
| 3 | 3 (Amit) | 5 (Room 301) | 2025-02-20 | 2025-02-22 | Rs. 7000 |

**Booking Details:**
- **Booking 1:** Rohan Patil booked Room 101 (Single) for 3 days
- **Booking 2:** Priya Sharma booked Room 201 (Double) for 2 days
- **Booking 3:** Amit Kumar booked Room 301 (Deluxe) for 2 days

**Note:** Room 103 is marked as unavailable because it was previously booked (not in current bookings but shows historical data).

---

## 💰 Sample Invoices Data (invoices.txt)

| Invoice ID | Booking ID | Payment Date | Payment Mode | Amount |
|------------|------------|--------------|--------------|--------|
| 1 | 1 | 2025-02-10 | UPI | Rs. 4500 |
| 2 | 2 | 2025-02-15 | Cash | Rs. 5000 |
| 3 | 3 | 2025-02-20 | Card | Rs. 7000 |

**Payment Modes Used:**
- UPI, Cash, Card

---

## 🚀 Quick Start Guide

### Step 1: Run the Application
```bash
java MainMenu
```

### Step 2: Explore Existing Data

**View All Rooms:**
1. Select option `1` (Room Management)
2. Select option `4` (View All Rooms)
3. You'll see all 8 rooms with their details

**View All Customers:**
1. Select option `2` (Customer Management)
2. Select option `2` (View All Customers)
3. You'll see all 5 customers

**View All Bookings:**
1. Select option `3` (Booking Management)
2. Select option `2` (View All Bookings)
3. You'll see all 3 bookings with customer and room details

**View Invoices:**
1. Select option `4` (Invoice Management)
2. Select option `2` (View Invoice)
3. Enter Booking ID: `1`, `2`, or `3`
4. You'll see formatted invoice

---

## 🧪 Test Scenarios

### Test 1: Search Existing Booking
1. Go to **Search** menu (option 5)
2. Select **Search Booking by ID** (option 1)
3. Enter Booking ID: `1`
4. You'll see Rohan Patil's booking details

### Test 2: Create New Booking
1. Go to **Booking Management** (option 3)
2. Select **Create New Booking** (option 1)
3. Use Customer ID: `4` (Sneha Desai)
4. Use Room ID: `2` (Room 102 - Available)
5. Enter dates: `2025-03-01` to `2025-03-03`
6. Booking will be created successfully!

### Test 3: Check Room Availability
1. Go to **Booking Management** (option 3)
2. Select **Check Room Availability** (option 3)
3. Enter Room ID: `1` (Room 101)
4. Enter dates: `2025-02-10` to `2025-02-13`
5. System will show: "Room is not available" (already booked)
6. Try dates: `2025-03-01` to `2025-03-03`
7. System will show: "Room is available"

### Test 4: Generate New Invoice
1. Create a new booking (as in Test 2)
2. Note the Booking ID (will be 4)
3. Go to **Invoice Management** (option 4)
4. Select **Generate Invoice** (option 1)
5. Enter Booking ID: `4`
6. Enter Payment Mode: `UPI`
7. Invoice will be generated and displayed!

---

## 📊 Data File Format

### rooms.txt Format
```
roomId|roomNumber|roomType|pricePerDay|isAvailable
```

**Example:**
```
1|101|Single|1500.00|true
```

### customers.txt Format
```
customerId|name|phone|idProof
```

**Example:**
```
1|Rohan Patil|9876543210|Aadhar: 1234-5678-9012
```

### bookings.txt Format
```
bookingId|customerId|roomId|checkInDate|checkOutDate|totalAmount
```

**Example:**
```
1|1|1|2025-02-10|2025-02-13|4500.00
```

### invoices.txt Format
```
invoiceId|bookingId|paymentDate|paymentMode|amountPaid
```

**Example:**
```
1|1|2025-02-10|UPI|4500.00
```

---

## 🔄 Adding Your Own Data

### Add New Room
1. Go to **Room Management** → **Add New Room**
2. Enter details:
   - Room Number: `104`
   - Room Type: `Single`
   - Price Per Day: `1600`
3. Room will be saved automatically!

### Add New Customer
1. Go to **Customer Management** → **Add New Customer**
2. Enter details:
   - Name: `Your Name`
   - Phone: `9876543215`
   - ID Proof: `Aadhar: 3456-7890-1234`
3. Customer ID will be auto-generated (6)

### Create New Booking
1. Go to **Booking Management** → **Create New Booking**
2. Select Customer ID and Room ID
3. Enter check-in and check-out dates
4. System calculates total automatically!

---

## ⚠️ Important Notes

1. **Date Format:** Always use `yyyy-MM-dd` format (e.g., 2025-02-10)
2. **Room Numbers:** Must be unique
3. **Auto-Generated IDs:** System automatically assigns next available ID
4. **Data Persistence:** All changes are saved immediately to files
5. **File Location:** Data files are in the same directory as Java files

---

## 🗑️ Reset Data (Optional)

If you want to start fresh, simply delete the data files:
```bash
# Windows
del rooms.txt customers.txt bookings.txt invoices.txt

# Linux/Mac
rm rooms.txt customers.txt bookings.txt invoices.txt
```

The system will create empty files when you add new data.

---

## 📝 Sample Test Cases

### Test Case 1: View Available Rooms
**Expected:** Should show 7 available rooms (Room 103 is unavailable)

### Test Case 2: Search Customer by Phone
**Input:** Phone: `9876543210`
**Expected:** Should find "Rohan Patil"

### Test Case 3: View Invoice for Booking 1
**Expected:** Should show invoice with:
- Invoice ID: 1
- Customer: Rohan Patil
- Room: 101 (Single)
- Amount: Rs. 4500
- Payment Mode: UPI

---

## 🎯 Learning Objectives

With this sample data, you can:
- ✅ Understand how data is stored
- ✅ See relationships between entities
- ✅ Test all features immediately
- ✅ Learn file format structure
- ✅ Practice creating new bookings
- ✅ Understand invoice generation

---

**Happy Learning! 🏨📚**

