// Abstract base class for all animals
public abstract class Animals {
    private String type;
    private String name;
    private int age;
    double mealSizes;
    protected String habitat;  // Can be accessed by subclasses
    public Animals() {} // Default constructor
    // Constructor to initialize type, name, and age
    public Animals(String type, String name, int age) {
        this.type = type;
        this.name = name;
        this.age = age;
        this.mealSizes = calculateMealSizes();  // Calculate meal size based on age
    }
    public int getAge() {
        return age;
    }
    public String getType() {
        return type;
    }
    public String getName() {
        return name;
    }
    public String getHabitat() {
        return habitat;
    }
    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }
    // Abstract method to be implemented by each animal to calculate their meal size
    public abstract double calculateMealSizes();

    // Abstract method to return the food name that the animal eats
    public abstract String getAnimalFoodName();
}

class Lion extends Animals {
    double baseAmount = 5;   // Base meal size in kg
    int baseAge = 5;         // Reference age for calculation

    public Lion() {}
    public Lion(String type ,String name, int age) {
        super(type,name, age);
        setHabitat("Removing bones and refreshing sand");  // Lion-specific habitat maintenance for animalVisitaiton if the personnel visit
    }
    @Override
    public double calculateMealSizes() {
        return baseAmount + ((getAge()-baseAge) * 0.050);
    }
    public String getAnimalFoodName() {   // Which type food Lion eats
        return "Meat";
    }
}

class Elephant extends Animals {
    private final double baseAmount = 10;
    private final int baseAge = 20;
    public Elephant(String type, String name, int age) {
        super(type,name, age);
        setHabitat("Washing the water area");  // Elephant-specific habitat task
    }
    @Override
    public double calculateMealSizes() {
        return baseAmount + ((getAge() - baseAge) * 0.015) ;
    }
    public String getAnimalFoodName() {   // Which type of food Elephant eats
        return "Plant";
    }
}

class Penguin extends Animals {
    private final double baseAmount = 3;
    private final int baseAge = 4;
    public Penguin(String type, String name, int age) {
        super(type, name, age );
        setHabitat("Replenishing ice and scrubbing walls");  // Penguin-specific habitat maintenance
    }
    @Override
    public double calculateMealSizes() {
        return baseAmount + ((getAge() - baseAge) * 0.040);
    }
    public String getAnimalFoodName() {   // Which type of food Elephant eats
        return "Fish";
    }
}

class Chimpanzee extends Animals {
    private final double baseAmount = 3;
    private final int baseAge = 10;
    public Chimpanzee(String type,String name, int age) {
        super(type, name, age);
        setHabitat("Sweeping the enclosure and replacing branches");  // Chimpanzee-specific habitat maintenance
    }
    @Override
    public double calculateMealSizes() {
        return baseAmount + ((getAge()-baseAge) * 0.025/2);
    }
    public String getAnimalFoodName() {
        return "Meat-Plant";   // Chimpanzees have a mixed diet
    }
}