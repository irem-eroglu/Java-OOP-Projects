import java.io.*; import java.util.*;
import java.util.stream.Collectors;
import java.util.Locale;
// This class manages the entire system including reading and writing all university-related information
public class ManagementSystem {
    ReadsInfo readsInfo = new ReadsInfo();  // Helper class to read and categorize input data
    String outputFile;  // Path to the output file
    List<List<String>> personList, departmentList, programList, courseList, assignmentList, gradeList;  // Lists of raw data read from files
    // Mappings from IDs to corresponding objects
    Map<String, Person> peopleMap;
    Map<String, Department> departmentMap;
    Map<String, Program> programMap;
    Map<String, Course> courseMap;
    AssignmentManager assignmentManager;   // Handles course assignments and grade processing

    public ManagementSystem(List<List<String>> personList,List<List<String>> departmentList,List<List<String>> programList,List<List<String>> courseList, List<List<String>> assignmentList,List<List<String>> gradeList, String outputFile)  {
        this.personList = personList;
        this.outputFile = outputFile;
        this.departmentList = departmentList;
        this.programList = programList;
        this.courseList = courseList;
        this.gradeList = gradeList;
        this.assignmentList = assignmentList;
    }
    // Main method to handle reading and categorizing all data
    public void reading() {
        writeToFile("Reading Person Information ");
        List<String> messages = readsInfo.categorizePerson(personList);
        if (!messages.isEmpty()) {
            for (String message : messages) {
                writeToFile(message);
            }
        }
        writeToFile("Reading Departments ");
        messages = readsInfo.categorizeDepartment(departmentList);
        if (!messages.isEmpty()) {
            for (String message : messages) {
                writeToFile("Academic Member Not Found with ID " +message);
            }
        }
        writeToFile("Reading Programs ");
        readsInfo.categorizeProgram(programList);
        writeToFile("Reading Courses ");
        messages = readsInfo.categorizeCourse(courseList);
        if (!messages.isEmpty()) {
            for (String message : messages) {
                writeToFile("Program " +message + " Not Found");
            }
        }
        // Retrieve the maps after categorization
        this.peopleMap = readsInfo.getPeopleMap();
        this.courseMap = readsInfo.getCourseMap();
        this.departmentMap = readsInfo.getDepartmentMap();
        this.programMap = readsInfo.getProgramMap();
        this.assignmentManager = new AssignmentManager(peopleMap, courseMap, this);

        writeToFile("Reading Course Assignments ");
        messages = assignmentManager.assignmentProcess(assignmentList);
        if (!messages.isEmpty()) {
            for (String message : messages) {
                writeToFile(message);
            }
        }
        writeToFile("Reading Grades ");
        messages = assignmentManager.gradeProcess(gradeList);
        if (!messages.isEmpty()) {
            for (String message : messages) {
                writeToFile(message);
            }
        }
        writeToFile("----------------------------------------");
    }
    // Writes information about all academic members and students
    public void peopleWriting() {
        writeToFile("            Academic Members");
        writeToFile("----------------------------------------");
        // Filter and sort academic members
        List<AcademicMember> academicList = new ArrayList<>();
        for (Person person : peopleMap.values()) {
            if (person instanceof AcademicMember) {
               academicList.add((AcademicMember) person);
            }}
        academicList.sort(Comparator.comparingInt(a -> Integer.parseInt(a.getID())));
        for (AcademicMember academicMember : academicList) {
            writeToFile("Faculty ID: " + academicMember.getID());
            writeToFile("Name: " + academicMember.getName());
            writeToFile("Email: " + academicMember.getEmail());
            writeToFile("Department: " + academicMember.getDepartment());
            writeToFile("");
        }

        writeToFile("----------------------------------------\n");
        writeToFile("----------------------------------------");
        writeToFile("                STUDENTS");
        writeToFile("----------------------------------------");
        // Filter and sort students
        List<Student> studentList = new ArrayList<>();
        for (Person person : peopleMap.values()) {
            if (person instanceof Student) {
            studentList.add((Student) person);}
        }
        studentList.sort(Comparator.comparingInt(a -> Integer.parseInt(a.getID())));

        for (Student student : studentList) {
            writeToFile("Student ID: " + student.getID());
            writeToFile("Name: " + student.getName());
            writeToFile("Email: " + student.getEmail());
            writeToFile("Major: " + student.getDepartment());
            writeToFile("Status: Active");
            writeToFile("");
        }
        writeToFile("----------------------------------------\n");
    }
    // Writes all department data
    public void departmentWriting() {
        writeToFile("---------------------------------------");
        writeToFile("              DEPARTMENTS");
        writeToFile("---------------------------------------");
        List<Department> departmentList = new ArrayList<>();
        for (Department department : departmentMap.values()){

            String headId = department.getDepartmentHead();
            String headName;
            if (headId.equals("Not assigned")) {
                headName = "Not assigned";
            } else {
                Person head = peopleMap.get("F_" + headId);
                headName = head.getName();
            }
            Department dep= new Department();
            writeToFile("Department Code: " + department.getDepartmentCode());
            writeToFile("Name: " + department.getDepartmentName());
            writeToFile("Head: " + headName);
            writeToFile("");
        }
        writeToFile("----------------------------------------\n");
    }
    // Writes all program data
    public void programWriting() {
        writeToFile("--------------------------------------");
        writeToFile("                PROGRAMS");
        writeToFile("---------------------------------------");
        List<Program> programList = new ArrayList<>(programMap.values());
        programList.sort(Comparator.comparing(Program::getProgramCode));
        for (Program program : programList) {
            writeToFile("Program Code: " + program.getProgramCode());
            writeToFile("Name: " + program.getProgramName());
            writeToFile("Department: " + program.getProgramDepartment());
            writeToFile("Degree Level: " + program.getDegreeLevel());
            writeToFile("Required Credits: " + program.getTotalCredit());
            List<Course> courses = program.getCourses();
            String courseCodes = courses.stream().map(Course::getCourseCode).collect(Collectors.joining(","));
            if (!courseCodes.isEmpty()) {
                writeToFile("Courses: {" + courseCodes + "}");
            }else{
                writeToFile("Courses: -");
            }

            writeToFile("");
        }
        writeToFile("----------------------------------------\n");
    }
    // Writes all course data
    public void courseWriting() {
        writeToFile("---------------------------------------");
        writeToFile("                COURSES");
        writeToFile("---------------------------------------");
        List<Course> courseList = new ArrayList<>(courseMap.values());
        courseList.sort(Comparator.comparing(Course::getCourseCode));

        for (Course course : courseList) {
            writeToFile("Course Code: " + course.getCourseCode());
            writeToFile("Name: " + course.getCourseName());
            writeToFile("Department: " + course.getCourseDepartment());
            writeToFile("Credits: " + course.getCredits());
            writeToFile("Semester: " + course.getSemester());
            writeToFile("");
        }
        writeToFile("----------------------------------------\n");
    }
    // Writes detailed course reports including students and grades
    public void assignmentWriting() {
        writeToFile("----------------------------------------");
        writeToFile("             COURSE REPORTS");
        writeToFile("----------------------------------------");
        List<Course> courseList = new ArrayList<>(courseMap.values());
        courseList.sort(Comparator.comparing(Course::getCourseCode));
        for (Course course : courseList) {
            writeToFile("Course Code: " + course.getCourseCode());
            writeToFile("Name: " + course.getCourseName());
            writeToFile("Department: " + course.getCourseDepartment());
            writeToFile("Credits: " + course.getCredits());
            writeToFile("Semester: " + course.getSemester());
            writeToFile("");
            AcademicMember instructor = course.getInstructor();
            if (instructor != null){
                writeToFile("Instructor: " + course.getInstructor().getName());
            }else {
                writeToFile("Instructor: Not assigned");
            }
            writeToFile("");
            writeToFile("Enrolled Students:" );
            for (Student student: course.getEnrolledStudents()){
                writeToFile("- " + student.getName() + " (ID: " + student.getID() + ")");
            }
            writeToFile("");
            writeToFile("Grade Distribution:");
            List<String> sortedGrades = Arrays.asList("A1", "A2", "B1", "B2", "C1", "C2", "D1", "D2", "F");
            Map<String, Integer> distribution = course.getGradeDistribution();
            for (String grade : sortedGrades) {
                if (distribution.containsKey(grade)) {
                    writeToFile(grade + ": " + distribution.get(grade));
                }
            }
            writeToFile("");
            double averageGrade = course.calculateAverageGrade();
            writeToFile("Average Grade: " + String.format(Locale.US,"%.2f", averageGrade));
            writeToFile("");
            writeToFile("----------------------------------------\n");
        }
    }
    // Writes detailed report for each student
    public void studentReportWriting() {
        writeToFile("\n----------------------------------------");
        writeToFile("            STUDENT REPORTS");
        writeToFile("----------------------------------------");
        List<Student> studentList = new ArrayList<>();
        for (Person person : peopleMap.values()) {
            if (person instanceof Student) {
                studentList.add((Student) person);}
        }
        studentList.sort(Comparator.comparingInt(a -> Integer.parseInt(a.getID())));
        for (Student student : studentList) {
            writeToFile("Student ID: " + student.getID());
            writeToFile("Name: " + student.getName());
            writeToFile("Email: " + student.getEmail());
            writeToFile("Major: " + student.getDepartment());
            writeToFile("Status: Active");
            writeToFile("");
            writeToFile("");
            writeToFile("Enrolled Courses:");
            if (student.getAssignedCourses().isEmpty()) {
                writeToFile("");
            }else {
                for (Course course : student.getAssignedCourses()) {
                    writeToFile("- " + course.getCourseName() + " (" + course.getCourseCode() + ")");
                }
            }
            writeToFile("");
            writeToFile("Completed Courses:");
            if (student.getAssignedCourses().isEmpty()) {
                writeToFile("");
            }else {
                for (Map.Entry<String, String> entry : student.getCourseGrades().entrySet()) {
                    String courseCode = entry.getKey();
                    Course course = courseMap.get(courseCode);
                    writeToFile("- " + course.getCourseName() + " (" + course.getCourseCode() + "): " + entry.getValue());
                }
            }
            writeToFile("");
            double gpa = student.calculateGPA(courseMap);
            writeToFile("GPA: " + String.format(Locale.US,"%.2f", gpa));
            writeToFile("----------------------------------------\n");
        }
    }
    // Utility method to append text to the output file
    public void writeToFile(String text) {
        try (FileWriter writer = new FileWriter(outputFile , true)){
            writer.write(text + "\n");
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
