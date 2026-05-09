import java.io.*;
import java.nio.charset.Charset;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        // Reading input file names from command-line arguments
        String personsInfo = args[0];
        String departmentsInfo = args[1];
        String programsInfo = args[2];
        String coursesInfo = args[3];
        String assignmentsInfo = args[4];
        String gradesInfo = args[5];
        String outputFile = args[6];
        // Reading data from input files into lists
        List<List<String>> personList = readTxt(personsInfo);
        List<List<String>> departmentList = readTxt(departmentsInfo);
        List<List<String>> programList = readTxt(programsInfo);
        List<List<String>> courseList = readTxt(coursesInfo);
        List<List<String>> assignmentList = readTxt(assignmentsInfo);
        List<List<String>> gradeList = readTxt(gradesInfo);
        // Creating a management system instance with all the input data
        ManagementSystem managementSystem = new ManagementSystem(personList,departmentList, programList, courseList, assignmentList, gradeList, outputFile);
        // Processing the input data and writing the output
        managementSystem.reading();
        managementSystem.peopleWriting();
        managementSystem.departmentWriting();
        managementSystem.programWriting();
        managementSystem.courseWriting();
        managementSystem.assignmentWriting();
        managementSystem.studentReportWriting();
    }
    // Reads a text file and returns its content as a list of string lists (rows and columns)
    public static List<List<String>> readTxt(String fileName) {
        List<List<String>> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(
                fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                data.add(new ArrayList<>(Arrays.asList(parts)));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }
}