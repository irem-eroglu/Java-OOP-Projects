import java.time.LocalDate;
import java.util.*;

public class LibraryUser {
    // Base class for all types of library users
    public boolean canBorrowItem;
    private String name;
    private String id;
    private String phoneNumber;
    private static Map<String, LibraryUser> mapUsers = new HashMap<>();
    protected Map<String, List<LocalDate>> borrowedItems = new HashMap<>(); // Map to store borrowed items with borrow and due dates
    private int penalty;
    private int borrowedItemCount = 0;

    public LibraryUser(String name, String id, String phoneNumber) {
        this.name = name; this.id = id; this.phoneNumber = phoneNumber;}
    public String getName() { return name; }
    public String getId() { return id; }
    public String getPhoneNumber() { return phoneNumber; }
    public LibraryUser() { }

    // Static map to store all users with their IDs
    public static Map<String, LibraryUser> getUsers() { return mapUsers; }

    // Categorizes and creates specific user objects based on the first element in each list
    public void categorizeUsers(List<List<String>> userList) {
        for (List<String> row : userList) {
            String name = row.get(1);
            String id = row.get(2);
            String phoneNumber = row.get(3);

            if (row.get(0).equals("S")) {
                String department = row.get(4);
                String faculty = row.get(5);
                String grade = row.get(6);
                mapUsers.put(id, new Student(name, id, phoneNumber, department, faculty, grade));
            }
            if (row.get(0).equals("A")) {
                String department = row.get(4);
                String faculty = row.get(5);
                String title = row.get(6);
                mapUsers.put(id, new AcademicMember(name, id, phoneNumber, department, faculty, title));
            }
            if (row.get(0).equals("G")) {
                String occupation = row.get(4);
                mapUsers.put(id, new Guest(name, id, phoneNumber, occupation));
            }
        }
    }
    //This method will be overridden based on the user type
    public int getMaxBorrowDate(){
        return 0;
    }
    public int getMaxBorrowedItemCount(){
        return 0;
    }
    // Adds a penalty for user
    public void addPenalty(int amount) {
        penalty += amount;
    }
    public void setPenalty(int amount) {
        penalty = amount;
    }
    public int getTotalPenalty() {
        return penalty;
    }
    // Adds a borrowed item with its borrow and due dates
    public void addBorrowItems(String itemId, LocalDate date) {
        LocalDate dueDate = date.plusDays(getMaxBorrowDate());
        List<LocalDate> dates = Arrays.asList(date, dueDate);
        borrowedItems.put(itemId, dates);
    }
    // Removes a borrowed item from user's borrowed list
    public void returnBorrowItems(String itemId) {
        borrowedItems.remove(itemId);
    }
    // Returns all borrowed items and their dates
    public Map<String, List<LocalDate>> getBorrowedItems() {
        return borrowedItems;
    }
    public int getBorrowedItemCount() {
        return borrowedItemCount;
    }
    //It counts how many items a user has borrowed
    public void setBorrowedItemCount(int amount) {
        borrowedItemCount += amount;
    }
    public boolean canBorrowItem(LibraryItem item) {
        return true;
    }
}

//Student class, inherits from LibraryUser
class Student extends LibraryUser {
    private String department;
    private String faculty;
    private String grade;
    public Student(String name, String id, String phoneNumber, String department, String faculty, String grade) {
        super(name, id, phoneNumber); this.department = department; this.faculty = faculty; this.grade = grade;
    }
    public String getDepartment() { return department; }
    public String getFaculty() { return faculty; }
    public String getGrade() { return grade; }
    @Override
    public int getMaxBorrowDate() {return 30;}         // Students can keep items for 30 days
    public int getMaxBorrowedItemCount() {return 5;}    // Students can borrow up to 5 items
    public boolean canBorrowItem(LibraryItem item) {    // Students cannot borrow reference items
        if (item.getType().equals("reference")) {
            return false;
        }
        return true;
    }
}
//AcademicMember class, inherits from LibraryUser
class AcademicMember extends LibraryUser {
    private String department;
    private String faculty;
    private String title;
    public AcademicMember(String name, String id, String phoneNumber, String department, String faculty, String title) {
        super(name, id, phoneNumber); this.department = department; this.faculty = faculty; this.title = title;
    }
    public String getDepartment() { return department; }
    public String getFaculty() { return faculty; }
    public String getTitle() { return title; }
    @Override
    public int getMaxBorrowDate() {return 15;}          // AcademicMember can keep items for 15 days
    public int getMaxBorrowedItemCount() {return 3;}    // AcademicMember can borrow up to 3 items
    public boolean canBorrowItem(LibraryItem item) {
        return true;
    }
}
//Guest class, inherits from LibraryUser
class Guest extends LibraryUser {
    private String occupation;
    public Guest(String name, String id, String phoneNumber, String occupation) {
        super(name, id, phoneNumber); this.occupation = occupation;
    }
    public String getOccupation() { return occupation; }
    @Override
    public int getMaxBorrowDate() {return 7;}               // Guest can keep items for 7 days
    public int getMaxBorrowedItemCount() {return 1;}       // Guest can borrow up to 1 item
    public boolean canBorrowItem(LibraryItem item) {       // Guest cannot borrow rare or limited items
        if (item.getType().equals("rare") || item.getType().equals("limited")) {
            return false;
        }
        return true;
    }
}
