public class MobilePhone {
    String brand;
    String model;
    double price;

    // 1. Default constructor
    public MobilePhone() {
        this.brand = "Unknown";
        this.model = "Unknown";
        this.price = 0.0;
    }

    // 2. Parameterized constructor
    public MobilePhone(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // 3. Copy constructor - creates a duplicate record from an existing object
    public MobilePhone(MobilePhone other) {
        this.brand = other.brand;
        this.model = other.model;
        this.price = other.price;
    }

    public void display() {
        System.out.printf("Brand: %-10s Model: %-15s Price: %.2f%n",
                brand, model, price);
    }

    public static void main(String[] args) {
        // Fixed-size array instead of ArrayList
        MobilePhone[] inventory = new MobilePhone[4];

        // Using default constructor
        inventory[0] = new MobilePhone();

        // Using parameterized constructor
        inventory[1] = new MobilePhone("Samsung", "Galaxy S24", 799.99);
        inventory[2] = new MobilePhone("Apple", "iPhone 15", 999.99);

        // Using copy constructor - duplicating an existing record
        // e.g., same model received in a new stock batch
        inventory[3] = new MobilePhone(inventory[1]);
        inventory[3].price = 749.99; // adjust price for the duplicate, rest stays same

        System.out.println("Mobile Phone Inventory:");
        System.out.println("------------------------------------------------------------");
        for (int i = 0; i < inventory.length; i++) {
            inventory[i].display();
        }
    }
}
