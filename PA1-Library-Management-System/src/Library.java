import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.io.*;
// The Library class manages all operations of the library system, such as borrowing,returning items, calculating penalties, displaying users and items, and writing results to a file.
public class Library {
    private String commandWrite;
    private HashMap<String, LibraryItem> mapItems;
    private HashMap<String, LibraryUser> mapUsers;
    private Map<String, String> itemUsermap = new HashMap<>();
    LibraryItem libraryItem = new LibraryItem();
    LibraryUser libraryUser = new LibraryUser();

    public Library(List<List<String>> itemList, List<List<String>> userList, String commandWrite) {
        this.commandWrite = commandWrite;
        mapItems = new HashMap<>();
        libraryItem.categorizeItems(itemList);
        mapItems.putAll(libraryItem.getItems());

        mapUsers = new HashMap<>();
        libraryUser.categorizeUsers(userList);
        mapUsers.putAll(libraryUser.getUsers());
    }

    // Appends the given text to the output file for logging purposes.
    public void writeToFile(String text) {
        try (FileWriter writer = new FileWriter(commandWrite , true)){
            writer.write(text + "\n");
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    // Checks whether a specific item is available for borrowing by verifying if it is currently borrowed and not overdue.
    public boolean isAvailable(String itemID) {
        for (LibraryUser user : mapUsers.values()) {
            if (user.getBorrowedItems().containsKey(itemID)) {
                LocalDate borrowDate = user.getBorrowedItems().get(itemID).get(0);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                String date = borrowDate.format(formatter);
                LocalDate dueDate = user.getBorrowedItems().get(itemID).get(1);
                if (LocalDate.now().isBefore(dueDate)) {
                    return false;
                }
                else {


                }
            }
        }
        return true;
    }

    // Allows a user to borrow an item if all borrowing conditions are satisfied. Checks penalty status, item availability, borrow limits, and user-specific restrictions.
    public void borrowItem(String userID, String itemID, String borrowDate) {
        LibraryUser user = mapUsers.get(userID);
        LibraryItem item = mapItems.get(itemID);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate borDate = LocalDate.parse(borrowDate, formatter);
        List<String> itemsToReturn = new ArrayList<>();
        for (Map.Entry<String, List<LocalDate>> entry : user.getBorrowedItems().entrySet()) {
            LocalDate existingReturnDate = entry.getValue().get(1);
            if (borDate.isAfter(existingReturnDate)) {
                String existingItemId = entry.getKey();
                itemsToReturn.add(existingItemId);
            }
        }
        for (String itemId : itemsToReturn) {
            user.returnBorrowItems(itemId);}
        if (user.getTotalPenalty() >= 6) {
            writeToFile(user.getName() + " cannot borrow " + item.getTitle() + ", you must first pay the penalty amount! " + user.getTotalPenalty() + "$");
            return;
        }
        if (!isAvailable(itemID)) {
            writeToFile(user.getName() + " cannot borrow " + item.getTitle()+ ", it is not available!");
            return;
        }
        if (user.getBorrowedItemCount()  >= user.getMaxBorrowedItemCount()) {
            writeToFile(user.getName() + " cannot borrow " + item.getTitle() + ", since the borrow limit has been reached!");
            return;
        }
        if (!user.canBorrowItem(item)){
            writeToFile(user.getName() + " cannot borrow " + item.getType() + " item!");
            return;
        }
        user.addBorrowItems(itemID, borDate);
        itemUsermap.put(itemID, user.getId());
        user.setBorrowedItemCount(1);
        applyPenalty(itemID, userID, borrowDate);
        writeToFile(user.getName() + " successfully borrowed! " + item.getTitle());
    }

    // If the item is overdue, a penalty is applied and the item is automatically returned.
    public void applyPenalty(String itemID, String userID, String date) {
        LibraryUser user = mapUsers.get(userID);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate borrowDate = LocalDate.parse(date, formatter);
        long daysBetween = ChronoUnit.DAYS.between(borrowDate, LocalDate.now()) + 1;
        int maxDays = user.getMaxBorrowDate();
        if (daysBetween > maxDays) {
            user.addPenalty(2);
            user.returnBorrowItems(itemID);
            user.setBorrowedItemCount(-1);
        }
    }

    // Resets the user's penalty to zero.
    public void payPenalty(String userID) {
        LibraryUser user = mapUsers.get(userID);
        user.setPenalty(0);
        writeToFile( user.getName() + " has paid penalty");
    }

    //Handles the return of a borrowed item by the user and updates the records.
    public void returnBorrowedItem(String userID, String itemID) {
        LibraryUser user = mapUsers.get(userID);
        LibraryItem item = mapItems.get(itemID);
        user.returnBorrowItems(itemID);
        user.setBorrowedItemCount(-1);
        writeToFile(user.getName() + " successfully returned " + item.getTitle());
    }

    // Displays detailed information about all users, sorted by ID.
    public void displayUsers() {
        writeToFile("");
        writeToFile("");
        List<LibraryUser> sortedUsers = new ArrayList<>(mapUsers.values());
        sortedUsers.sort(Comparator.comparing(LibraryUser::getId));
        for (LibraryUser user : sortedUsers) {
            writeToFile("------ User Information for "+ user.getId()+ " ------");
            if (user instanceof Student) {
                writeToFile("Name: " + user.getName() + " Phone: " + user.getPhoneNumber());
                writeToFile("Faculty: "+((Student) user).getFaculty()+ " Department: "+((Student) user).getDepartment()+ " Grade: "+((Student) user).getGrade() + "th");
            }
            if (user instanceof AcademicMember) {
                writeToFile("Name: " +((AcademicMember) user).getTitle()+ " " +user.getName() + " Phone: " + user.getPhoneNumber());
                writeToFile("Faculty: "+((AcademicMember) user).getFaculty()+ " Department: "+((AcademicMember) user).getDepartment());
            }
            if (user instanceof Guest) {
                writeToFile("Name: " + user.getName() + " Phone: " + user.getPhoneNumber());
                writeToFile("Occupation: " + ((Guest) user).getOccupation());
            }
            writeToFile("");
        }
    }

    // Displays all library items with their current status (Available or Borrowed)
    public void displayItems() {
        writeToFile("");
        List<LibraryItem> sortedItems = new ArrayList<>(mapItems.values());
        sortedItems.sort(Comparator.comparing(LibraryItem::getId));
        for (LibraryItem item : sortedItems) {
            String statusInfo;
            if (isAvailable(item.getId())) {
                statusInfo = "Available";
            } else {
                String userID = itemUsermap.get(item.getId());
                LibraryUser borrower = mapUsers.get(userID);
                LocalDate borrowDate = borrower.getBorrowedItems().get(item.getId()).get(0);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                String date = borrowDate.format(formatter);
                statusInfo = "Borrowed Borrowed Date: " + date + " Borrowed by: " + borrower.getName();
            }
            writeToFile("------ Item Information for " + item.getId() + " ------");
            writeToFile("ID: " + item.getId() + " Name: " + item.getTitle() + " Status: " + statusInfo);
            if (item instanceof Book) {
                writeToFile("Author: " + ((Book) item).getAuthor() + " Genre: " + ((Book) item).getCategory());
            }
            if (item instanceof Magazine) {
                writeToFile("Publisher: " + ((Magazine) item).getPublisher() + " Category: " + ((Magazine) item).getCategory());
            }
            if (item instanceof DVD) {
                writeToFile("Director: " + ((DVD) item).getDirector() + " Category: " + ((DVD) item).getCategory() + " Runtime: " + ((DVD) item).getRuntime());
            }
            writeToFile("");
        }
    }
}










