public class Category {
    private String code;
    private String name;

    public Category(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Convert multiple data into one String
    public String toString() {
        return code + "," + name;
    }

    // Convert one String into multiple data
    public static Category fromString(String categoryString) {
        String[] parts = categoryString.split(",");
        return new Category(parts[0], parts[1]);
    }
}
