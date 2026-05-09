import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public class AssignmentManager {
    private Map<String, Person> peopleMap;
    private Map<String, Course> courseMap;
    private ManagementSystem managementSystem;

    public AssignmentManager(Map<String, Person> peopleMap, Map<String, Course> courseMap, ManagementSystem managementSystem) {
        this.peopleMap = peopleMap;
        this.courseMap = courseMap;
        this.managementSystem = managementSystem;
    }
    // Processes a list of assignments (student or academic member to course)
    public List<String> assignmentProcess(List<List<String>> assignmentList) {
        List<String> errorMessages = new ArrayList<>();
        for (List<String> assignment : assignmentList) {
            String personType = assignment.get(0);
            String personId = assignment.get(1);
            String courseCode = assignment.get(2);

            String keys = personType + "_" + personId;
            // Check if the person exists in the system
            try{ if(!(peopleMap.containsKey(keys))) {
                if(personType.equals("S")){
                throw new Exceptions.InvalidStudent("Student Not Found with ID " + personId);
                }else {
                    throw new Exceptions.InvalidAcademicMember("Academic Member Not Found with ID " + personId);
                }
            }
            }catch (Exceptions.InvalidStudent | Exceptions.InvalidAcademicMember e){
                errorMessages.add(e.getMessage());
                continue;
            }
            // Check if the course exists in the system
            try {
                if (!courseMap.containsKey(courseCode)) {
                    throw new Exceptions.InvalidCourse("Course " + courseCode + " Not Found");
                }
            }catch (Exceptions.InvalidCourse e){
                errorMessages.add(e.getMessage());
                continue;
            }
            // Retrieve the person and course objects
            Person person = peopleMap.get(keys);
            Course course = courseMap.get(courseCode);
            // Assign the course to a student or academic member
            if (person instanceof Student) {
                Student student = (Student) person;
                student.addCourse(course);
                course.addEnrolledStudent(student);
            }else if (person instanceof AcademicMember) {
                AcademicMember academicMember = (AcademicMember) person;
                academicMember.addCourse(course);
                course.setInstructor(academicMember);
            }
        }
    return errorMessages;}
    // Processes a list of grades assigned to students for specific courses
    public List<String> gradeProcess(List<List<String>> gradeList) {
        List<String> errorMessages = new ArrayList<>();
        for (List<String> grade : gradeList){
            String letterGrade = grade.get(0);
            String studentId = grade.get(1);
            String courseCode = grade.get(2);
            String keys  = "S_" + studentId; //Creating key format for student
            // Check if student exists
            try {
                if ((!peopleMap.containsKey(keys))) {
                    throw new Exceptions.InvalidStudent("Student Not Found with ID " + studentId);
                }
            }catch (Exceptions.InvalidStudent e){
                errorMessages.add(e.getMessage());
                continue;
            }
            // Check if course exists
            try{
                if (!courseMap.containsKey(courseCode)) {
                    throw new Exceptions.InvalidCourse("Course " + courseCode +" Not Found");
                }
            }catch (Exceptions.InvalidCourse e){
                errorMessages.add(e.getMessage());
                continue;
            }
            // Validate the letter grade format
            try {
                if (GradeControl.isValidGrade(letterGrade)) {
                    throw new Exceptions.InvalidGrade("Invalid letter grade");
                }
            }catch (Exceptions.InvalidGrade e){
                errorMessages.add(e.getMessage());
                continue;
            }
            // Assign grade to student and update course records
            Person person = peopleMap.get(keys);
            Student student = (Student) person;
            Course course = courseMap.get(courseCode);

            student.addGrade(letterGrade, courseCode);
            student.getAssignedCourses().remove(course);  // Remove course from student's assigned (enrolled) list
            course.addStudentGrade(letterGrade, studentId); // Remove course from student's assigned list
        }
        return errorMessages;
    }
}
