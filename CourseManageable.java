public interface CourseManageable {
    void enrollCourse(String courseCode, int units);
    void dropCourse(String courseCode);
}