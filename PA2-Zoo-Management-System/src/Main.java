import java.util.*; import java.io.*;

public class Main {
    public static void main(String[] args) {
        // Get file paths from command-line arguments
        String animalsInfo = args[0];
        String personsInfo = args[1];
        String foodInfo = args[2];
        String commandInfo = args[3];
        String commandWrite = args[4];

        // Read the contents of the input files into lists. Every
        List<List<String>> animalsList = readTxt(animalsInfo);
        List<List<String>> personsList = readTxt(personsInfo);
        List<List<String>> foodsList = readTxt(foodInfo);
        List<List<String>> commandsList = readTxt(commandInfo);

        // Create a ZooManagement object with the data and output file path
        ZooManagement zooManagement = new ZooManagement(animalsList, personsList,foodsList,commandWrite);
        // Before the commend process initialize internal structures with input data
        zooManagement.initializingInformation(animalsList, personsList, foodsList);

        // Process each command in the commands list
        for (List<String> command : commandsList) {
            if (command.get(0).equals("List Food Stock")) {
                zooManagement.listFoodStock();
            }else if (command.get(0).equals("Animal Visitation")) {
                zooManagement.animalVisitation(command.get(1), command.get(2));
            }else if (command.get(0).equals("Feed Animal")) {
                zooManagement.feedAnimal(command.get(1),command.get(2),command.get(3));
            }

        }
    }
    // Reads a file and returns the content as a list of lists of strings
    public static List<List<String>> readTxt(String fileName) {
        List<List<String>> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(
                fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                data.add(new ArrayList<>(Arrays.asList(parts)));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }
}
