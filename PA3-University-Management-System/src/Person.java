import java.util.*;
// Abstract base class representing a person in the system (Student or AcademicMember)
public abstract class Person {
    // Common attributes for all persons
    private String type;
    private String ID;
    private String name;
    private String email;
    private String department;
    public Person(String type, String ID, String name, String email, String department) {
        this.type = type; this.ID = ID; this.name = name; this.email = email; this.department = department;
    }
    public Person() {}
    // Getter methods
    public String getType() {return type;}
    public String getID() {return ID;}
    public String getName() {return name;}
    public String getEmail() {return email;}
    public String getDepartment() {return department;}
}
// Class representing a student, inherits from Person and implements Assignable
class Student extends Person implements Assignable{
    private List<Course> assignedCourses = new ArrayList<>();  // List of courses assigned to the student
    private Map<String, String> courseGrades = new HashMap<>();  // Stores grades for each course (courseCode -> letterGrade)


    public Student(String type, String ID, String name, String email, String department) {
        super(type, ID, name, email, department);
    }
    public Student(){}
    // Returns the list of assigned courses
    public List<Course> getAssignedCourses() {
        return assignedCourses;
    }
    // Adds a course to the student's assigned list
    public void addCourse(Course course) {
        assignedCourses.add(course);
    }
    // Adds a grade for a course
    public void addGrade(String grade, String courseCode) {
        courseGrades.put(courseCode, grade);
    }
    // Returns all course grades
    public Map<String, String> getCourseGrades() {
        return courseGrades;
    }
    // Calculates GPA based on the letter grades and course credits
    public double calculateGPA(Map<String, Course> courseMap) {
        double totalGPA = 0.0;
        int counter = 0;
        for (Map.Entry<String, String> entry : courseGrades.entrySet()) {
            String courseCode = entry.getKey();
            String grade = entry.getValue();
            Course course = courseMap.get(courseCode);
            if (course == null) {continue;}
            double gradeValue = GradeControl.letterToGpa(grade);
            int credit = Integer.parseInt(course.getCredits());
            totalGPA += gradeValue * credit;
            counter += credit;
        }
        if (counter == 0) {return 0.0;}
        return Math.round((totalGPA/ counter)* 100.0) / 100.0;
    }
}
// Class representing an academic member, inherits from Person and implements Assignable
class AcademicMember extends Person implements Assignable{
    // List of courses assigned to the academic member
    private List<Course> assignedCourses = new ArrayList<>();
    public AcademicMember(String type, String ID, String name, String email, String department) {
        super(type, ID, name, email, department);
    }
    // Adds a course to the academic member's assigned list
    public void addCourse(Course course) {
        assignedCourses.add(course);
    }
}



