public class ExamPrep extends PlanItem {

    private Course course;
    private int chapters;

    public ExamPrep(String title, Course course, int estimatedHours, int daysUntilDue, int chapters) {
        super(title, estimatedHours, daysUntilDue);
        this.course = course;
        this.chapters = chapters;
    }

    @Override
    public boolean isUrgent() {
        return !completed && daysUntilDue <= 3;
    }

    @Override
    public String toString() {
        return "ExamPrep{title='" + title +
                "', course='" + course.getName() +
                "', chapters=" + chapters +
                ", estHours=" + estimatedHours +
                ", dueIn=" + daysUntilDue +
                ", completed=" + completed + "}";
    }
}
