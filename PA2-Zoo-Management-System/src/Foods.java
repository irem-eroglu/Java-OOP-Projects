import java.util.HashMap; import java.util.List; import java.util.Map; import java.util.Locale;
// This class represents a food type used to feed animals in the zoo
public class Foods {
    private String type;
    private double amount; // Current amount of this food type in stock (in kg or unit)
    private Map<String, Foods> mapFoods= new HashMap<>(); // A map to store all food items by type

    public Foods() {}
    public Foods(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }

    //  Categorizes food data by reading the list and populating mapFoods. Each entry in the list represents a food type and its available amount.
    public void categorizeFoods(List<List<String>> foodsList) {
         for (List<String> row : foodsList) {
             String type = row.get(0);
             double amount = Double.parseDouble(row.get(1));
             mapFoods.put(type, new Foods(type, amount));
         }
    }
    // Returns the map of all categorized food types
    public Map<String, Foods> getMapFoods() {
        return mapFoods;
    }
    public String getType() {
        return type;
    }
    public double getAmount() {
        return amount;
    }
    // Decreases the amount of food by a used amount after feeding an animal.
    public void setAmount(double usedAmount) {
        this.amount -= usedAmount;
    }
    // Returns the amount of food as a string with 3 decimal places.
    @Override
    public String toString() {
        return String.format(Locale.US, "%.3f", amount);
    }
}
