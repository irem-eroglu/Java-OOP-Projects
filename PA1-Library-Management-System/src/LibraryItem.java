import java.util.*;

public class LibraryItem {
    // Base class for all library items
    private String id;
    private String title;
    private String category;
    private String type;
    // Static map that stores all items using their ID as key
    private static Map<String, LibraryItem> mapItems = new HashMap<>();

    public LibraryItem(String id, String title, String category, String type) {
        this.id = id; this.title = title; this.category = category; this.type = type;}

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getType() { return type; }

    public LibraryItem() { }

    public static Map<String, LibraryItem> getItems() { return mapItems; }
    // Categorizes items from a given list and stores them in the map
    public void categorizeItems(List<List<String>> itemList) {
        for (List<String> row : itemList) {
            String id = row.get(1);
            String title = row.get(2);
            String category = row.get(4);

            if (row.get(0).equals("B")) {
                String author = row.get(3);
                String type = row.get(5);
                mapItems.put(id, new Book(id, title, author, category, type));
            }

            if (row.get(0).equals("M")) {
                String publisher = row.get(3);
                String type = row.get(5);
                mapItems.put(id, new Magazine(id, title, publisher, category, type));
            }
            if (row.get(0).equals("D")) {
                String director = row.get(3);
                String runtime = row.get(5);
                String type = row.get(6);
                mapItems.put(id, new DVD(id, title, director, category, runtime, type));
            }
        }
    }
}
// Book class, inherits from LibraryItem
class Book extends LibraryItem{
    private String author;
    public Book(String id, String title, String author, String category, String type) {
        super(id, title, category, type);
        this.author = author;
    }
    public String getAuthor() { return author; }
}
// Magazine class, inherits from LibraryItem
class Magazine extends LibraryItem{
    private String publisher;
    public Magazine(String id, String title, String publisher, String category, String type) {
        super(id, title, category, type);
        this.publisher = publisher;
    }
    public String getPublisher() { return publisher; }
}
// DVD class, inherits from LibraryItem
class DVD extends LibraryItem{
    private String director;
    private String runtime;
    public DVD(String id, String title, String director, String category, String runtime, String type) {
        super(id, title, category, type);
        this.director = director;
        this.runtime = runtime;
    }
    public String getDirector() { return director; }
    public String getRuntime() { return runtime; }
}