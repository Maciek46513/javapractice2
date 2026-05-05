import java.util.Arrays;

// Definition of the TravelPlaza class that extends the Business class
public class TravelPlaza extends Business {
    // Instance variables to store information specific to a travel plaza
    private String[] diningOptions;   // Array to store available dining options
    private String[] shoppingOptions; // Array to store available shopping options
    private boolean fuel;             // Flag to indicate if fuel service is available

    // Constructor to initialize the TravelPlaza object
    public TravelPlaza(int registrationNumber, FranchiseOwner owner, int year, double dailySales, double annualSales,
                       String[] diningOptions, String[] shoppingOptions, boolean fuel) {
        // Call the superclass constructor to initialize the common business attributes
        super(registrationNumber, owner, year, dailySales, annualSales);
        this.diningOptions = diningOptions;
        this.shoppingOptions = shoppingOptions;
        this.fuel = fuel;
    }

    // Getters and setters for TravelPlaza instance variables

    // Getter for retrieving the available dining options in the travel plaza
    public String[] getDiningOptions() {
        return diningOptions;
    }

    // Setter for updating the available dining options in the travel plaza
    public void setDiningOptions(String[] diningOptions) {
        this.diningOptions = diningOptions;
    }

    // Getter for retrieving the available shopping options in the travel plaza
    public String[] getShoppingOptions() {
        return shoppingOptions;
    }

    // Setter for updating the available shopping options in the travel plaza
    public void setShoppingOptions(String[] shoppingOptions) {
        this.shoppingOptions = shoppingOptions;
    }

    // Getter for checking if the travel plaza offers fuel service
    public boolean hasFuel() {
        return fuel;
    }

    // Setter for updating the fuel service availability in the travel plaza
    public void setFuel(boolean fuel) {
        this.fuel = fuel;
    }

    // Overriding the toString() method to provide a string representation of the TravelPlaza object
    @Override
    public String toString() {
        return super.toString() +
                "\nDining Options: " + Arrays.toString(diningOptions) +
                "\nShopping Options: " + Arrays.toString(shoppingOptions) +
                "\nFuel Service: " + fuel;
    }
}
