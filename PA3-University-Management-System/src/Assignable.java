public interface Assignable {
    /**
     * Assigns the specified course to the implementing individual.
     * - For a Student: this means enrolling them in the course.
     * - For an AcademicMember: this means assigning them as the course instructor.
     */
    void addCourse(Course course);
}
