import java.io.Serializable;

/**
 * Customer class represents a hotel customer with their details
 */
public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int customerId;
    private String name;
    private String phone;
    private String idProof; // Aadhar/Passport/PAN
    
    // Constructor
    public Customer(int customerId, String name, String phone, String idProof) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.idProof = idProof;
    }
    
    // Getters and Setters
    public int getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getIdProof() {
        return idProof;
    }
    
    public void setIdProof(String idProof) {
        this.idProof = idProof;
    }
    
    @Override
    public String toString() {
        return String.format("Customer ID: %d | Name: %s | Phone: %s | ID Proof: %s",
                customerId, name, phone, idProof);
    }
}

