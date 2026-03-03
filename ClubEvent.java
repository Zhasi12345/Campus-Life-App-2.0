public class ClubEvent extends PlanItem {

    private String location;

    public ClubEvent(String title, String location, int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours, daysUntilDue);
        this.location = location;
    }

    @Override
    public boolean isUrgent() {
        return !completed && daysUntilDue < 1;
    }

    @Override
    public String toString() {
        return "ClubEvent{title='" + title +
                "', location='" + location +
                "', estHours=" + estimatedHours +
                ", dueIn=" + daysUntilDue +
                ", completed=" + completed + "}";
    }
}

