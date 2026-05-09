import java.util.*;
// Class representing a university department
public class Department {
    private String departmentCode;
    private String departmentName;
    private String departmentDescription;
    private String departmentHead;
    public Department(String departmentCode, String departmentName, String departmentDescription, String departmentHead) {
        this.departmentCode = departmentCode; this.departmentName = departmentName;
        this.departmentDescription = departmentDescription; this.departmentHead = departmentHead;
    }
    public Department(){}
    // Getter methods for all fields
    public String getDepartmentCode() {return departmentCode;}
    public String getDepartmentName() {return departmentName;}
    public String getDepartmentDescription() {return departmentDescription;}
    public String getDepartmentHead() {return departmentHead;}
}
// Class representing an academic program under a department
class Program  {
    private String programCode;
    private String programName;
    private String programDescription;
    private String programDepartment;
    private String degreeLevel;
    private String totalCredit;
    public Program(String programCode, String programName, String programDescription, String programDepartment, String degreeLevel, String totalCredit) {
        this.programCode = programCode; this.programName = programName;
        this.programDescription = programDescription; this.programDepartment = programDepartment;
        this.degreeLevel = degreeLevel;
        this.totalCredit = totalCredit;
    }
    private List<Course> courses = new ArrayList<>();

    // Add a course to this program
    public void addCourse(Course course) {
        courses.add(course);
    }
    // Returns the list of courses in the program
    public List<Course> getCourses() {
        return courses;
    }
    public String getProgramCode() {return programCode;}
    public String getProgramName() {return programName;}
    public String getProgramDescription() {return programDescription;}
    public String getProgramDepartment() {return programDepartment;}
    public String getDegreeLevel() {return degreeLevel;}
    public String getTotalCredit() {return totalCredit;}
}
// Class representing a university course
class Course  {
    private String courseCode;
    private String courseName;
    private String courseDepartment;
    private String credits;
    private String semester;
    private String programCode;

    private AcademicMember instructor;
    private List<Student> enrolledStudents = new ArrayList<>();
    private Map<String, String> studentGrades = new HashMap<>();
    private Map<String, Integer> gradeDistribution = new HashMap<>();

    public Course(String courseCode, String courseName, String courseDepartment, String credits, String semester, String programCode) {
        this.courseCode = courseCode; this.courseName = courseName;
        this.courseDepartment = courseDepartment; this.credits = credits;
        this.semester = semester;
        this.programCode = programCode;
    }
    public String getCourseCode() {return courseCode;}
    public String getCourseName() {return courseName;}
    public String getCourseDepartment() {return courseDepartment;}
    public String getCredits() {return credits;}
    public String getSemester() {return semester;}
    public String getProgramCode() {return programCode;}

    // Set and get the instructor
    public void setInstructor(AcademicMember instructor) {
        this.instructor = instructor;
    }
    public AcademicMember getInstructor() {
        return instructor;}
    // Add a student to the enrolled list
    public void addEnrolledStudent(Student student) {
        enrolledStudents.add(student);}
    // Return the list of enrolled students
    public List<Student> getEnrolledStudents() {
        return enrolledStudents;}
    // Assign grade to a student and update grade distribution
    public void addStudentGrade(String grade, String studentId) {
        studentGrades.put(studentId, grade);
        gradeDistribution.put(grade,gradeDistribution.getOrDefault(grade, 0)+1);
    }
    // Getters for student grades and distribution
    public Map<String, String> getStudentGrades() {
        return studentGrades;
    }
    public Map<String, Integer> getGradeDistribution() {
        return gradeDistribution;
    }
    // Calculates the average GPA based on assigned grades
    public double calculateAverageGrade() {
        double sum = 0;
        int counter = 0;
        for (String grade : studentGrades.values()) {
            double value = GradeControl.letterToGpa(grade);
            if (value != 0) {
                sum += value;
                counter++;
            }
        }
        return counter == 0 ? 0.0 : Math.round((sum / counter)*100.0) / 100.0;
    }
}
