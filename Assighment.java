
public class Assighment extends PlanItem {

    private Course course;

    public Assighment(String title, Course course, int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours, daysUntilDue);
        this.course = course;
    }

    public Course getCourse() {
        return course;
    }

    @Override
    public boolean isUrgent() {
        return !completed && daysUntilDue <= 2;
    }

    @Override
    public String toString() {
        return "Assignment{title='" + title +
                "', course='" + course.getName() +
                "', estHours=" + estimatedHours +
                ", dueIn=" + daysUntilDue +
                ", completed=" + completed + "}";
    }
}
