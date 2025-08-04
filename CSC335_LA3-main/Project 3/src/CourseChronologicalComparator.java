import java.util.Comparator;

public class CourseChronologicalComparator implements Comparator<Course> {
    @Override
    public int compare(Course c1, Course c2) {
        int yearComparison = c1.getYear().compareTo(c2.getYear());
        if (yearComparison == 0) {
            return c1.getSem().compareTo(c2.getSem());
        }
        return yearComparison;
    }
}
