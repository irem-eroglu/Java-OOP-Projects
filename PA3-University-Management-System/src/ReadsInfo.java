import java.util.*;
public class ReadsInfo {
    // Maps for storing different entities by their unique identifiers
    private Map<String, Person> mapPeople = new HashMap<>();
    private Map<String, Department> mapDepartment = new HashMap<>();
    private Map<String, Program> mapProgram = new HashMap<>();
    private Map<String, Course> mapCourse = new HashMap<>();
    // Categorizes people based on type (Student or Academic Member) and stores them in mapPeople
    public List<String> categorizePerson(List<List<String>> personList) {
        List<String> errorMessages = new ArrayList<>();
        for (List<String> person : personList) {
            try {
                String type = person.get(0);
                String id = person.get(1);
                String name = person.get(2);
                String email = person.get(3);
                String department = person.get(4);
                String key = type + "_" + id;
                if (person.get(0).equals("S")) {
                    mapPeople.put(key, new Student(type, id, name, email, department));
                } else if (person.get(0).equals("F")) {
                    mapPeople.put(key, new AcademicMember(type, id, name, email, department));
                } else {
                    throw new Exceptions.InvalidPersonType("Invalid Person Type");
                }
            }catch (Exceptions.InvalidPersonType e) {
                errorMessages.add(e.getMessage()); // Collect invalid type errors
            }
        }
        return errorMessages;
    }
    // Returns the map of all people
    public Map<String, Person> getPeopleMap() {
        return mapPeople;
    }
    // Categorizes departments and assigns heads if valid academic members are found
    public List<String> categorizeDepartment(List<List<String>> departmentList) {
        List<String> errorMessages = new ArrayList<>();
        for (List<String> department : departmentList) {
            String departmentCode = department.get(0);
            String departmentName = department.get(1);
            String departmentDescription = department.get(2);
            String departmentHead = department.get(3);
            try {
                // Only assign the head if the academic member exists
                if (mapPeople.containsKey("F_" + departmentHead)) {
                    Department dep = new Department(departmentCode, departmentName, departmentDescription, departmentHead);
                    mapDepartment.put(departmentCode, dep);
                } else {
                    // If invalid, assign "Not assigned" and throw exception
                    String depHead = "Not assigned";
                    Department dep = new Department(departmentCode, departmentName, departmentDescription, depHead);
                    mapDepartment.put(departmentCode, dep);
                    throw new Exceptions.InvalidAcademicMember(departmentHead);
                }
            }catch (Exceptions.InvalidAcademicMember e){
                errorMessages.add(e.getMessage());  // Collect invalid academic member errors
            }
        }
        return errorMessages;
    }
    // Categorizes programs and stores them in mapProgram
    public void categorizeProgram(List<List<String>> programList) {
        for (List<String> program : programList) {
            String programCode = program.get(0);
            String programName = program.get(1);
            String programDescription = program.get(2);
            String programDepartment = program.get(3);
            String degreeLevel = program.get(4);
            String totalCredit = program.get(5);
            Program pro = new Program(programCode, programName, programDescription, programDepartment, degreeLevel, totalCredit);
            mapProgram.put(programCode, pro);
        }
    }
    // Categorizes courses, validates associated programs, and links courses to programs
    public List<String> categorizeCourse(List<List<String>> courseList) {
        List<String> errorMessages = new ArrayList<>();
        for (List<String> course : courseList) {
            String courseCode = course.get(0);
            String courseName = course.get(1);
            String courseDepartment = course.get(2);
            String courseCredit = course.get(3);
            String semester = course.get(4);
            String programCode = course.get(5);
            try{
                if (mapProgram.containsKey(programCode)) {
                    Course c = new Course(courseCode, courseName, courseDepartment, courseCredit, semester, programCode);
                    mapCourse.put(courseCode, c);
                    mapProgram.get(programCode).addCourse(c);   // Add course to related program
                }else{
                    throw new Exceptions.InvalidProgram(programCode);
                }
            }catch (Exceptions.InvalidProgram e){
                errorMessages.add(e.getMessage());  // Collect invalid program errors
            }
        }
        return errorMessages;
    }
    // Returns the map of all departments
    public Map<String, Department> getDepartmentMap() {
        return mapDepartment;
    }
    // Returns the map of all programs
    public Map<String, Program> getProgramMap() {
        return mapProgram;
    }
    // Returns the map of all courses
    public Map<String, Course> getCourseMap() {
        return mapCourse;
    }
}
