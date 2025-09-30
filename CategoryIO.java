import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryIO {
    private static final String FILE_NAME = "category.txt";
    private List<Category> category;

    public CategoryIO() {
        category = new ArrayList<>();
        loadCategoryListFromFile();
    }

    public List<Category> getCategory() {
        return category;
    }

    public void saveCategory(Category category) {
        this.category.add(category);
        saveCategoryListToFile();
    }

    public void deleteCategory(String code) {
        category.removeIf(cat -> cat.getCode().equals(code));
        saveCategoryListToFile();
    }

    public void updateCategory(String oldCode, String newName, String newCode) {
        for (Category cat : category) {
            if (cat.getCode().equals(oldCode)) {
                cat.setName(newName);
                cat.setCode(newCode);
                break;
            }
        }
        saveCategoryListToFile();
    }

    private void loadCategoryListFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                category.add(Category.fromString(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveCategoryListToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Category cat : category) {
                bw.write(cat.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}



