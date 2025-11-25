import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Invoice class represents a booking invoice with payment details
 */
public class Invoice implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int invoiceId;
    private int bookingId;
    private LocalDate paymentDate;
    private String paymentMode; // Cash/UPI/Card
    private double amountPaid;
    
    // Constructor
    public Invoice(int invoiceId, int bookingId, LocalDate paymentDate, String paymentMode, double amountPaid) {
        this.invoiceId = invoiceId;
        this.bookingId = bookingId;
        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
        this.amountPaid = amountPaid;
    }
    
    // Getters and Setters
    public int getInvoiceId() {
        return invoiceId;
    }
    
    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }
    
    public int getBookingId() {
        return bookingId;
    }
    
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }
    
    public LocalDate getPaymentDate() {
        return paymentDate;
    }
    
    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }
    
    public String getPaymentMode() {
        return paymentMode;
    }
    
    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }
    
    public double getAmountPaid() {
        return amountPaid;
    }
    
    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return String.format("Invoice ID: %d | Booking ID: %d | Payment Date: %s | Mode: %s | Amount: Rs. %.2f",
                invoiceId, bookingId, paymentDate.format(formatter), paymentMode, amountPaid);
    }
}

