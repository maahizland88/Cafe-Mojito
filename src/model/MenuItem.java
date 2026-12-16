package model;

public class MenuItem {

    private int id;
    private String itemName;
    private String category;
    private double price;
    private String description;

    public MenuItem(int id, String itemName, String category,
                    double price, String description) {

        this.id = id;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }
    public void setItemName(String itemName) {
    this.itemName = itemName;
}

public void setCategory(String category) {
    this.category = category;
}

public void setPrice(double price) {
    this.price = price;
}

public void setDescription(String description) {
    this.description = description;
}
}