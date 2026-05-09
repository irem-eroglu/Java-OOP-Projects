// Custom exception container class to handle different types of domain-specific errors
public class Exceptions {
    // Thrown when an invalid person type is encountered (e.g., not "S" or "F")
    public static class InvalidPersonType extends Exception {
        public InvalidPersonType(String message) {super(message);}
    }
    // Thrown when an academic member cannot be found using the given ID
    public static class InvalidAcademicMember extends Exception {
        public InvalidAcademicMember(String message) {super(message);}
    }
    // Thrown when a student cannot be found using the given ID
    public static class InvalidStudent extends Exception {
        public InvalidStudent(String message) {super(message);}
    }
    // Thrown when a program code provided does not match any existing program
    public static class InvalidProgram extends Exception {
        public InvalidProgram(String message) {super(message);}
    }
    // Thrown when a course cannot be found using the provided course code
    public static class InvalidCourse extends Exception {
        public InvalidCourse(String message) {super(message);}
    }
    // Thrown when an invalid or unrecognized grade is entered
    public static class InvalidGrade extends Exception {
        public InvalidGrade(String message) {super(message);}
    }
}
