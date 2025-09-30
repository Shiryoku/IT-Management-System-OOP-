import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerManagement {
    private static final String FILE_NAME = "customers.txt";
    private List<Customer> customers;

    public CustomerManagement() {
        customers = new ArrayList<>();
        loadCustomersFromFile();
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
        saveCustomersToFile();
    }

    public void updateCustomer(String id, Customer updatedCustomer) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerId().equals(id)) {
                customers.set(i, updatedCustomer);
                break;
            }
        }
        saveCustomersToFile();
    }

    public void deleteCustomer(String id) {
        customers.removeIf(customer -> customer.getCustomerId().equals(id));
        saveCustomersToFile();
    }

    public List<Customer> getCustomers() {
        return new ArrayList<>(customers);
    }

    public Customer getCustomerById(String id) {
        for (Customer customer : customers) {
            if (customer.getCustomerId().equals(id)) {
                return customer;
            }
        }
        return null;
    }

    private void loadCustomersFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                customers.add(Customer.fromString(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveCustomersToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Customer customer : customers) {
                bw.write(customer.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
