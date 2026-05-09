import java.io.*; import java.util.*;
public class ZooManagement {
    String commandWrite; // Output file name for logging commands
    People people = new People(); // People manager (visitors or personnel)
    AnimalManagement animalManagement = new AnimalManagement(); // Animal manager
    Foods foods =  new Foods(); // Food manager

    private Map<String, Foods> foodStock = foods.getMapFoods(); // Map of food types to their available stock
    /*
     Constructor initializes all categories: people, animals, foods.
     Also stores the file name for command logging.
     */
    public ZooManagement(List<List<String>> animalList, List<List<String>> peopleList,List<List<String>> foodList, String commandWrite) {
        this.commandWrite = commandWrite;
        people.categorizePeople(peopleList);
        animalManagement.categorizeAnimals(animalList);
        foods.categorizeFoods(foodList);
        this.foodStock = foods.getMapFoods(); // Retrieve updated food map
    }

    public void feedAnimal(String id, String animalName, String numberOfMeals) {
        writeToFile("***Processing new Command***");
        try {
            // 1. Check if person exists
            if (!people.getMapPeople().containsKey(id)) {
                throw new ZooExceptions.PersonNotFoundException("There are no visitors or personnel with the id " + id);
            }
            People person = people.getMapPeople().get(id);
            // 2. Check if animal exists
            if (!animalManagement.getMapAnimals().containsKey(animalName)) {
                throw new ZooExceptions.AnimalNotFoundException("There are no animals with the name " + animalName + ".");
            }
            // 3. Visitors cannot feed animals
            if (person instanceof Visitor){
                writeToFile(person.getName()+ " tried to feed " + animalName);
                throw new ZooExceptions.UnauthorizedFeedingException("Visitors do not have the authority to feed animals.");
            }
            // 4. Invalid meal input
            int numOfMeals;
            try {
                numOfMeals = Integer.parseInt(numberOfMeals);
            }catch (NumberFormatException e){
                writeToFile("Error processing command: Feed Animal,"+ person.getId() + ","+animalName+"," + numberOfMeals);
                throw new ZooExceptions.InvalidMealInputException("For input string: \"" + numberOfMeals + "\"");
            }

            Animals animal = animalManagement.getMapAnimals().get(animalName);
            writeToFile(person.getName()+ " attempts to feed " + animal.getName() + ".");

            if (!(animal instanceof Chimpanzee)) {

                double mealAmount = animal.calculateMealSizes() * numOfMeals;

                if (foodStock.get(animal.getAnimalFoodName()).getAmount() < mealAmount) {  // 5. not enough food
                    throw new ZooExceptions.NotEnoughFoodException("Not enough " + animal.getAnimalFoodName());
                }else{
                    foodStock.get(animal.getAnimalFoodName()).setAmount(mealAmount); // Reduce the food
                     switch (animal.getType()){
                        case "Penguin":
                            writeToFile(animal.getName() + " has been given " + String.format(Locale.US,"%.3f",mealAmount) +" kgs of various kinds of fish");
                            break;
                        case "Elephant":
                            writeToFile(animal.getName() + " has been given " + String.format(Locale.US,"%.3f",mealAmount) +" kgs assorted fruits and hay");
                            break;
                        default:
                            writeToFile(animal.getName() + " has been given " + String.format(Locale.US,"%.3f",mealAmount) +" kgs of " + animal.getAnimalFoodName().toLowerCase());
                        }
                    }

            }else{ // 6. Chimpanzee needs BOTH Meat and Plant
                double mealAmount = animal.calculateMealSizes() * numOfMeals;

                if (foodStock.get("Meat").getAmount() < mealAmount) {
                    throw new ZooExceptions.NotEnoughFoodException("Not enough Meat");
                }
                else if (foodStock.get("Plant").getAmount() < mealAmount) {
                    throw new ZooExceptions.NotEnoughFoodException("Not enough Plant" );
                }else {
                foodStock.get("Meat").setAmount(mealAmount);
                foodStock.get("Plant").setAmount(mealAmount);
                writeToFile(animalName + " has been given " +  String.format(Locale.US,"%.3f",mealAmount) +" kgs of meat and " +  String.format(Locale.US,"%.3f",mealAmount) + " kgs of leaves" );}
            }

            writeToFile("***********************************");

        }catch (ZooExceptions.InvalidMealInputException | ZooExceptions.AnimalNotFoundException | ZooExceptions.NotEnoughFoodException| ZooExceptions.PersonNotFoundException | ZooExceptions.UnauthorizedFeedingException e) {
            writeToFile("Error: " + e.getMessage());
            writeToFile("***********************************");
        }
    }
    /*
     Handles the 'Visit Animal' command.
     Visitors can visit, while personnel perform cleaning.
     */
    public void animalVisitation(String id, String animalName) {
        writeToFile("***Processing new Command***");
        try {
            // 1. Check person
            if (!people.getMapPeople().containsKey(id)) {
                throw new ZooExceptions.PersonNotFoundException("There are no visitors or personnel with the id " + id);
            }
            People person = people.getMapPeople().get(id);
            // 2. Check animal
            if (!animalManagement.getMapAnimals().containsKey(animalName)) {
                writeToFile(person.getName() + " attempts to clean UnknownAnimal's habitat.");
                throw new ZooExceptions.AnimalNotFoundException("There are no animals with the name " + animalName + ".");
            }
            // 3. Visitors just visit, others clean
            if (person instanceof Visitor){
                writeToFile(person.getName()+ " tried to register for a visit to " + animalName + ".");
                writeToFile(person.getName()+ " successfully visited " + animalName + ".");
                writeToFile("***********************************");
            }else {
                Animals animal = animalManagement.getMapAnimals().get(animalName);
                writeToFile(person.getName()+ " attempts to clean " + animalName + "'s habitat.");
                writeToFile(person.getName()+ " started cleaning " + animalName + "'s habitat.");
                writeToFile("Cleaning " + animalName + "'s habitat: "  + animal.habitat + ".");
                writeToFile("***********************************");
            }

        } catch (ZooExceptions.AnimalNotFoundException | ZooExceptions.PersonNotFoundException e) {
            writeToFile("Error: " + e.getMessage());
            writeToFile("***********************************");
        }
    }
    // Lists the current food stock.
    public void listFoodStock() {
        writeToFile("***Processing new Command***");
        writeToFile("Listing available Food Stock:");
        writeToFile("Plant: " + foodStock.get("Plant") + " kgs");
        writeToFile("Fish: " + foodStock.get("Fish") + " kgs");
        writeToFile("Meat: " + foodStock.get("Meat") + " kgs");
        writeToFile("***********************************");
    }

    // Logs initial information at startup: animals, people, and food.
    public void initializingInformation(List<List<String>> animalList, List<List<String>> peopleList,List<List<String>> food){
        writeToFile("***********************************");
        writeToFile("***Initializing Animal information***");
        for (List<String> row : animalList) {
            writeToFile("Added new " + row.get(0) + " with name " + row.get(1) + " aged " + row.get(2) + ".");
        }
        writeToFile("***********************************");
        writeToFile("***Initializing Visitor and Personnel information***");
        for (List<String> row : peopleList) {
            writeToFile("Added new " + row.get(0)+ " with id " + row.get(2) + " and name " + row.get(1) + ".");
        }
        writeToFile("***********************************");
        writeToFile("***Initializing Food Stock***");
        for (List<String> row : food) {
            String key = row.get(0);
            writeToFile("There are " + foodStock.get(key) + " kg of " + key +" in stock");
        }
        writeToFile("***********************************");
    }
    // Helper method to write log entries into the output file.
    public void writeToFile(String text) {
        try (FileWriter writer = new FileWriter(commandWrite , true)){
            writer.write(text + "\n");
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}

