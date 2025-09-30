import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProductIO {
    private static final String FILE_NAME = "products.txt";
    private List<Product> products;

    public ProductIO() {
        products = new ArrayList<>();
        loadProductListFromFile();
    }

    public List<Product> getProducts() {
        return products;
    }

    public void saveProduct(Product product) {
        this.products.add(product);
        saveProductListToFile();
    }

    public void deleteProduct(String id) {
        products.removeIf(prod -> prod.getId().equals(id));
        saveProductListToFile();
    }

    public void updateProduct(String oldId, String newId, String newName, double newPrice, int newQuantity, String newCategoryCode) {
        // Check if the new ID is already taken
        if (!oldId.equals(newId) && isIdExists(newId)) {
            throw new IllegalArgumentException("ID " + newId + " already exists.");
        }

        for (Product prod : products) {
            if (prod.getId().equals(oldId)) {
                prod.setId(newId); // Set new ID
                prod.setName(newName);
                prod.setPrice(newPrice);
                prod.setQuantity(newQuantity);
                prod.setCategoryCode(newCategoryCode);
                break;
            }
        }
        saveProductListToFile();
    }

    private boolean isIdExists(String id) {
        return products.stream().anyMatch(prod -> prod.getId().equals(id));
    }

    private void loadProductListFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                products.add(Product.fromString(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveProductListToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Product prod : products) {
                bw.write(prod.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}