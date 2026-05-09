import java.util.HashMap; import java.util.List; import java.util.Map;
// This class represents people in the zoo system and handles categorization
public class People {
    private String type;
    private String name;
    private String id;
    private Map<String, People> mapPeople = new HashMap<>();  // Stores people by ID

    public People() {}
    public People(String type, String name, String id) {
        this.type = type;
        this.name = name;
        this.id = id;
    }
    public String getType() {
        return type;
    }
    public String getName() {
        return name;
    }
    public String getId() {
        return id;
    }
    //Categorizes people from the given list by creating Visitor or Personnel objects and stores them in the mapPeople map.
    public void categorizePeople(List<List<String>> personList)  {
        for (List<String> person : personList) {
            String type = person.get(0);
            String name = person.get(1);
            String id = person.get(2);

            switch (type) {
                case "Visitor":
                    mapPeople.put(id, new Visitor(type, name, id));
                    break;
                case "Personnel":
                    mapPeople.put(id, new Personnel(type, name, id));
                    break;
            }
        }
    }
    //  Returns the map of people categorized by their ID.
    public Map<String, People> getMapPeople() {
        return mapPeople;
    }
}
// Represents a zoo personnel
class Personnel extends People {
    public Personnel(String type, String name, String id) {
        super(type, name, id);
    }
}
// Represents a zoo visitor
class Visitor extends People {
    public Visitor(String type, String name, String id) {
        super(type, name, id);
    }
}
