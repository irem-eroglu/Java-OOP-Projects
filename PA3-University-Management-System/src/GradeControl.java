//The GradeControl class provides utility methods for validating letter grades and converting them into GPA values within the university management system.
public class GradeControl {
    //Checks if the provided grade string is a valid letter grade.Valid grades include: A1, A2, B1, B2, C1, C2, D1, D2, F3.
    public static boolean isValidGrade(String grade) {
        if (grade == "A1"||grade == "A2"||grade == "B1"||grade == "B2" ||grade == "C1"||grade == "C2"||grade == "D1"||grade == "D2"||grade == "F3") {
            return true;
        }
        return false;
    }
    //Converts a valid letter grade to its corresponding GPA value.
    public static double letterToGpa(String grade) {
        switch (grade) {
            case "A1":
                return 4.0;
                case "A2":
                    return 3.5;
                    case "B1":
                        return 3.0;
                        case "B2":
                            return 2.5;
                            case "C1":
                                return 2.0;
                                case "C2":
                                    return 1.5;
                                    case "D1":
                                        return 1.0;
                                        case "D2":
                                            return 0.5;
                                            case "F3":
                                                return 0.0;
        }
        return 0;
    }
}
