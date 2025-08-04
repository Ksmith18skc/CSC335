import java.util.Comparator;

public class CourseNumberComparator implements Comparator<Course> {
    @Override
    public int compare(Course c1, Course c2) {
        return c1.getCourseNum().compareTo(c2.getCourseNum());
    }
}
