import java.io.*;
import java.util.*;
public class Main {
    // Main method: Reads input files, initializes the library system, and processes commands.
    public static void main(String[] args) {
        //Consequently path to the items, users, commands data file
        String itemRead = args[0];
        String userRead = args[1];
        String commandRead = args[2];
        String commandWrite = args[3];
        List<List<String>> itemList = readTxt(itemRead);
        List<List<String>> userList = readTxt(userRead);
        List<List<String>> commandList = readTxt(commandRead);

        // Create a Library object using the item and user data, and set the output path for writing results
        Library library = new Library(itemList, userList, commandWrite);

        //A for loop is used to iterate over the command line arguments and call the corresponding method based on each argument.
        for (List<String> operation : commandList) {
            if (operation.get(0).equals("borrow")) {
                library.borrowItem(operation.get(1), operation.get(2), operation.get(3));
            }
            if (operation.get(0).equals("pay")) {
                library.payPenalty(operation.get(1));
            }
            if (operation.get(0).equals("return")) {
                library.returnBorrowedItem(operation.get(1), operation.get(2));
            }
            if (operation.get(0).equals("displayUsers")) {
                library.displayUsers();
            }
            if (operation.get(0).equals("displayItems")) {
                library.displayItems();
            }
        }
    }
    //"The readTxt method takes the information received as argv and stores each line as a separate list within a main list."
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