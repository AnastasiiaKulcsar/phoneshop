/*
 * Project and Training 1 - Computer Science, Berner Fachhochschule
 */

package phoneshop;
public class PhoneShop {
    // Instance variables
    private final String owner;
    private int phoneStock;
    private int phoneCaseStock;

    // Constructor
    public PhoneShop(String owner) {
        this.owner = owner;
        this.phoneStock = 0;
        this.phoneCaseStock = 0;
    }

    // Getter for the owner
    public String getOwner() {
        return owner;
    }

    // Getter for phone stock
    public int getPhoneStock() {
        return phoneStock;
    }

    // Getter for phone case stock
    public int getPhoneCaseStock() {
        return phoneCaseStock;
    }

    // Method to add phones to stock
    public void addPhones(int number) {
        if (number > 0) {
            phoneStock += number;
        }
    }

    // Method to add cases to stock
    public void addCases(int number) {
        if (number > 0) {
            phoneCaseStock += number;
        }
    }

    // Method to sell a phone
    public String sellPhone() {
        if (phoneStock > 0) {
            phoneStock--;
            return "OK";
        } else {
            return "NOK";
        }
    }

    // Method to sell a phone case
    public String sellPhoneCase() {
        if (phoneCaseStock > 0) {
            phoneCaseStock--;
            return "OK";
        } else {
            return "NOK";
        }
    }


    
 // Main method for testing (optional)
    public static void main(String[] args) {
        PhoneShop store = new PhoneShop("Alice");

        System.out.println("Owner: " + store.getOwner());
        System.out.println("Initial phone stock: " + store.getPhoneStock());
        System.out.println("Initial phone case stock: " + store.getPhoneCaseStock());

        // Adding stock
        store.addPhones(5);
        store.addCases(3);
        System.out.println("Updated phone stock: " + store.getPhoneStock());
        System.out.println("Updated phone case stock: " + store.getPhoneCaseStock());

        // Selling phones and cases
        System.out.println("Sell phone: " + store.sellPhone());
        System.out.println("Sell phone case: " + store.sellPhoneCase());
        System.out.println("Phone stock after selling: " + store.getPhoneStock());
        System.out.println("Phone case stock after selling: " + store.getPhoneCaseStock());

        // Trying to sell beyond stock
        for (int i = 0; i < 15; i++) {
            System.out.println("Sell phone: " + store.sellPhone());
        }
    }
}

