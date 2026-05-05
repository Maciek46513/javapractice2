// CISC 124 Assignment 2
// Submitted by: Maciej Bawol (20280751)
// Date of Submission: July 27, 2023

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Create instances of FranchiseOwner
        FranchiseOwner owner1 = new FranchiseOwner("John Doe", 40, 10);
        FranchiseOwner owner2 = new FranchiseOwner("Jane Smith", 35, 8);

        // Create instances of businesses (Restaurant, Supermarket, TravelPlaza)
        Restaurant restaurant1 = new Restaurant(1001, owner1, 2010, 1500.0, 550000.0,
                                                true, false, new String[]{"Burger", "Pizza"}, 4, 50);
        Supermarket supermarket1 = new Supermarket(2001, owner2, 2005, 3000.0, 1000000.0,
                                                  2000, 25.0, new String[]{"Groceries", "Electronics"});
        TravelPlaza travelPlaza1 = new TravelPlaza(3001, owner1, 2015, 2500.0, 800000.0,
                                                   new String[]{"Restaurant A", "Restaurant B"},
                                                   new String[]{"Gift Shop", "Clothing Store"}, true);

        // Create a registry and add the businesses
        Registry registry = new Registry();
        registry.addBusiness(restaurant1);
        registry.addBusiness(supermarket1);
        registry.addBusiness(travelPlaza1);

        // Perform operations on the registry
        registry.printRegistry();
        double avgDailySales = registry.averageDailySales();
        double avgYearlySales = registry.averageYearlySales();

        System.out.println("Average Daily Sales: $" + avgDailySales);
        System.out.println("Average Yearly Sales: $" + avgYearlySales);
    }
}
