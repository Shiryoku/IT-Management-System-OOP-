public class Customer {
    private String customerId;
    private String customerName;
    private String customerPhone;

    public Customer(String customerId, String customerName, String customerPhone) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String  customerId) {
        this. customerId = customerId;
    }

    public String getcustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getcustomerPhone() {
        return customerPhone;
    }

    public void setcustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    @Override
    public String toString() {
        return customerId + "," + customerName + "," + customerPhone;
    }

    public static Customer fromString(String customerString) {
        String[] parts = customerString.split(",");
        return new Customer(parts[0], parts[1], parts[2]);
    }
}
