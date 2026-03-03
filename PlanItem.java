public abstract class PlanItem {

    protected String title;
    protected int daysUntilDue;
    protected int estimatedHours;
    protected boolean completed;

    public PlanItem(String title, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysUntilDue() {
        return daysUntilDue;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public abstract boolean isUrgent();

    @Override
    public abstract String toString();
}
