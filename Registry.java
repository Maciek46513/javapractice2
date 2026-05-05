import java.util.ArrayList;

// Definition of the Registry class
public class Registry {
    // ArrayList to store the collection of businesses
    private ArrayList<Business> businessCollection;

    // Constructor to initialize the Registry object
    public Registry() {
        businessCollection = new ArrayList<>();
    }

    // Method to add a Business object to the registry
    public void addBusiness(Business business) {
        businessCollection.add(business);
    }

    // Method to print the registry and details of all businesses
    public void printRegistry() {
        for (Business business : businessCollection) {
            System.out.println(business.toString());
            System.out.println("------------------------");
        }
    }

    // Method to calculate the average daily sales of all businesses
    public double averageDailySales() {
        if (businessCollection.isEmpty())
            return 0;

        double totalDailySales = 0;
        for (Business business : businessCollection) {
            totalDailySales += business.getDailySales();
        }
        return totalDailySales / businessCollection.size();
    }

    // Method to calculate the average yearly sales of all businesses
    public double averageYearlySales() {
        if (businessCollection.isEmpty())
            return 0;

        double totalAnnualSales = 0;
        for (Business business : businessCollection) {
            totalAnnualSales += business.getAnnualSales();
        }
        return totalAnnualSales / businessCollection.size();
    }
}
