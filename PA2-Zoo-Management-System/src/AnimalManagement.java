import java.util.*;
// This class manages the creation and categorization of animal objects
public class AnimalManagement {
    // A map that stores animals with their names as keys for quick access
    private Map<String, Animals> mapAnimals = new HashMap<>();

    /*This method takes a list of raw animal data (from file) and creates specific animal objects (Lion, Elephant, etc.)
     based on their type. */
    public void categorizeAnimals(List<List<String>> animalsList) {
        for (List<String> animal : animalsList) {
            String type = animal.get(0);
            String name = animal.get(1);
            int age = Integer.parseInt(animal.get(2));
            // Create the appropriate animal object and add it to the map
            switch (type) {
                case "Lion":
                    mapAnimals.put(name, new Lion(type, name, age));
                    break;
                case "Elephant":
                    mapAnimals.put(name, new Elephant(type, name, age));
                    break;
                case "Penguin":
                    mapAnimals.put(name, new Penguin(type, name, age));
                    break;
                case "Chimpanzee":
                    mapAnimals.put(name, new Chimpanzee(type, name, age));
                    break;
            }
        }
    }
    //Getter method for accessing the map of animals.Useful for other classes to retrieve animal instances by name.
    public Map<String, Animals> getMapAnimals() {
        return mapAnimals;
    }
}
