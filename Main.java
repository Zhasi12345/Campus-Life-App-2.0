import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course math = new Course("Discrete Math", "Dr. Kim", 5);

        ArrayList<PlanItem> items = new ArrayList<>();

        items.add(new Assighment("Lab 1", oop, 3, 1));
        items.add(new Assighment("Project", oop, 8, 5));
        items.add(new ExamPrep("Math Final Prep", math, 10, 3, 5));
        items.add(new ClubEvent("Coding Club Meeting", "Room 101", 2, 0));


        System.out.println("  ");
        System.out.println(" + ALL PLAN ITEMS + ");
        System.out.println("  ");
        for (PlanItem item : items) {
            System.out.println(item);
            System.out.println("  ");
            if (item.isUrgent()) {
                System.out.println(" URGENT!");
                System.out.println("  ");
            }
        }

        int totalRemaining = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalRemaining += item.getEstimatedHours();
            }
        }
        System.out.println("\nTotal remaining hours: " + totalRemaining);
        System.out.println("  ");

        items.get(0).markCompleted();
        System.out.println("\nAfter marking first item completed:");
        System.out.println("  ");
        System.out.println(items.get(0));
        System.out.println("  ");

        totalRemaining = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalRemaining += item.getEstimatedHours();
            }
        }
        System.out.println("New total remaining hours: " + totalRemaining);
        System.out.println("  ");
    }
}
