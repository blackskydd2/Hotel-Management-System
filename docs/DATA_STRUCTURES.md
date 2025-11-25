# Data Structures Used in Hotel Reservation System

This document specifies all data structures used in the project.

## 📊 Primary Data Structures

### 1. **ArrayList** (java.util.ArrayList)
**Location:** `ReservationManager.java`

**Usage:**
- **4 ArrayList instances** to store collections:
  - `List<Room> rooms` - Stores all room objects
  - `List<Customer> customers` - Stores all customer objects
  - `List<Booking> bookings` - Stores all booking objects
  - `List<Invoice> invoices` - Stores all invoice objects

**Why ArrayList?**
- ✅ Dynamic size (grows automatically)
- ✅ Fast random access (O(1) for get operation)
- ✅ Maintains insertion order
- ✅ Easy to iterate and search
- ✅ Perfect for storing collections of objects

**Code Reference:**
```java
private List<Room> rooms;
private List<Customer> customers;
private List<Booking> bookings;
private List<Invoice> invoices;

// Initialization
this.rooms = new ArrayList<>();
this.customers = new ArrayList<>();
this.bookings = new ArrayList<>();
this.invoices = new ArrayList<>();
```

**Operations Used:**
- `add()` - Add new elements
- `remove()` - Remove elements
- `stream()` - For filtering and searching
- `isEmpty()` - Check if collection is empty
- `size()` - Get collection size

---

### 2. **List Interface** (java.util.List)
**Location:** Multiple files

**Usage:**
- Used as return type for methods
- Provides abstraction over ArrayList implementation
- Used in method signatures and return types

**Code Reference:**
```java
public List<Room> getAllRooms()
public List<Customer> getAllCustomers()
public List<Booking> getAllBookings()
public List<Room> getAvailableRooms()
```

---

### 3. **String Array** (String[])
**Location:** `FileManager.java`

**Usage:**
- Used for parsing pipe-delimited file data
- Splits file lines into individual fields

**Code Reference:**
```java
String[] parts = line.split("\\|");
// Example: "1|101|Single|1500.00|true" → ["1", "101", "Single", "1500.00", "true"]
```

**Operations:**
- `split()` - Split string into array
- Array indexing `parts[0]`, `parts[1]`, etc.

---

## 🔍 Supporting Data Structures & Algorithms

### 4. **Java Streams API** (java.util.stream)
**Location:** `ReservationManager.java`

**Usage:**
- Used for filtering and searching operations
- Provides functional programming approach

**Operations:**
- `stream()` - Convert collection to stream
- `filter()` - Filter elements based on condition
- `findFirst()` - Get first matching element
- `mapToInt()` - Map to integer stream
- `max()` - Find maximum value
- `collect(Collectors.toList())` - Collect results to list

**Examples:**
```java
// Search room by ID
return rooms.stream()
    .filter(r -> r.getRoomId() == roomId)
    .findFirst()
    .orElse(null);

// Get available rooms
return rooms.stream()
    .filter(Room::isAvailable)
    .collect(Collectors.toList());

// Find maximum ID
nextRoomId = rooms.stream()
    .mapToInt(Room::getRoomId)
    .max()
    .orElse(0) + 1;
```

---

### 5. **Enhanced For Loop (For-Each)**
**Location:** Multiple files

**Usage:**
- Iterate through collections
- Used in `FileManager.java` for saving data
- Used in `ReservationManager.java` for searching

**Code Reference:**
```java
// Iterate through rooms
for (Room room : rooms) {
    // Process each room
}

// Iterate through bookings
for (Booking booking : bookings) {
    // Check availability
}
```

---

## 📝 Data Structure Summary Table

| Data Structure | Type | Location | Purpose | Time Complexity |
|---------------|------|----------|---------|----------------|
| `ArrayList<Room>` | Collection | ReservationManager | Store all rooms | O(1) add, O(n) search |
| `ArrayList<Customer>` | Collection | ReservationManager | Store all customers | O(1) add, O(n) search |
| `ArrayList<Booking>` | Collection | ReservationManager | Store all bookings | O(1) add, O(n) search |
| `ArrayList<Invoice>` | Collection | ReservationManager | Store all invoices | O(1) add, O(n) search |
| `List` Interface | Interface | Multiple files | Abstraction layer | Depends on implementation |
| `String[]` | Array | FileManager | Parse file data | O(1) access |
| Stream API | Functional | ReservationManager | Filter/search operations | O(n) for filtering |

---

## 🎯 Why These Data Structures?

### **ArrayList Advantages:**
1. **Dynamic Size**: No need to pre-allocate memory
2. **Order Preservation**: Maintains insertion order (important for booking history)
3. **Fast Access**: O(1) random access by index
4. **Easy Iteration**: Simple to loop through elements
5. **Built-in Methods**: Rich set of utility methods

### **Why Not HashMap?**
- HashMap would be faster for lookups (O(1) vs O(n))
- But ArrayList is simpler and sufficient for this project size
- Maintains order which is useful for displaying data
- Easier to understand for educational purposes

### **Why Not HashSet?**
- HashSet doesn't allow duplicates (good for unique constraints)
- But we need to maintain order and allow multiple bookings
- ArrayList with manual duplicate checking is more flexible

---

## 🔄 Data Flow

```
User Input → MainMenu
    ↓
ReservationManager (uses ArrayList)
    ↓
FileManager (uses String[] for parsing)
    ↓
Text Files (rooms.txt, customers.txt, etc.)
```

---

## 💡 Alternative Data Structures (Future Enhancement)

If you want to optimize the system, consider:

1. **HashMap<Integer, Room>** - For O(1) room lookup by ID
   ```java
   Map<Integer, Room> roomMap = new HashMap<>();
   ```

2. **HashMap<String, Customer>** - For O(1) customer lookup by phone
   ```java
   Map<String, Customer> customerMap = new HashMap<>();
   ```

3. **TreeSet<Booking>** - For sorted bookings by date
   ```java
   Set<Booking> sortedBookings = new TreeSet<>(Comparator.comparing(Booking::getCheckInDate));
   ```

4. **HashSet<String>** - For unique room numbers
   ```java
   Set<String> roomNumbers = new HashSet<>();
   ```

---

## 📊 Memory Considerations

- **ArrayList**: Each list stores references to objects
- **Memory Efficient**: Only stores object references, not copies
- **Scalability**: Can handle thousands of records efficiently
- **File Storage**: Data persisted to text files, not kept only in memory

---

## ✅ Summary

**Primary Data Structure:** **ArrayList** (4 instances)
- Used for: Rooms, Customers, Bookings, Invoices
- Operations: Add, Remove, Search, Iterate
- Time Complexity: O(1) for add, O(n) for search

**Supporting Structures:**
- **List Interface**: Abstraction layer
- **String Array**: File parsing
- **Streams API**: Functional operations

**Total Collections Used:** 4 ArrayLists
**Total Data Structures:** 5 (including String array)

---

*This project demonstrates practical use of Java Collections Framework with ArrayList as the primary data structure for managing hotel reservation data.*

