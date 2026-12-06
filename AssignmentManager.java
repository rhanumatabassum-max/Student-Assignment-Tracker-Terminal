
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class AssignmentManager {

    private List<Assignment> assignments;

    private DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("dd-MM-uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    public AssignmentManager() {
        assignments = FileManager.getAllAssignments();
    }

    // Validate due date
    private boolean isValidDate(String date) {
        try {
            LocalDate.parse(date, formatter);
            return true;

        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Add assignment
    public void addAssignment(Scanner sc) {

        System.out.print("Enter assignment title: ");
        String title = sc.nextLine();

        if (title.trim().isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }

        System.out.print("Enter course name: ");
        String course = sc.nextLine();

        if (course.trim().isEmpty()) {
            System.out.println("Course cannot be empty!");
            return;
        }

        System.out.print("Enter due date (DD-MM-YYYY): ");
        String dueDate = sc.nextLine();

        if (!isValidDate(dueDate)) {
            System.out.println("Invalid due date! Please use DD-MM-YYYY.");
            return;
        }

        System.out.print("Enter priority (High/Medium/Low): ");
        String priority = sc.nextLine();

        if (!priority.equalsIgnoreCase("High") &&
            !priority.equalsIgnoreCase("Medium") &&
            !priority.equalsIgnoreCase("Low")) {

            System.out.println("Invalid priority!");
            return;
        }

        Assignment assignment = new Assignment(
            title, course, dueDate, priority, "Pending"
        );

        if (FileManager.saveAssignment(assignment)) {
            assignments.add(assignment);
            System.out.println("Assignment added successfully!");
        } else {
            System.out.println("Could not save assignment!");
        }
    }

    // View assignments
    public void viewAssignments() {

        if (assignments.isEmpty()) {
            System.out.println("No assignments found!");
            return;
        }

        System.out.println("\n===== ASSIGNMENT LIST =====");

        for (int i = 0; i < assignments.size(); i++) {

            Assignment a = assignments.get(i);

            System.out.println("\nAssignment No: " + (i + 1));
            System.out.println("Title: " + a.getTitle());
            System.out.println("Course: " + a.getCourse());
            System.out.println("Due Date: " + a.getDueDate());
            System.out.println("Priority: " + a.getPriority());
            System.out.println("Status: " + a.getStatus());
        }
    }

    // Update assignment
    public void updateAssignment(Scanner sc) {

        viewAssignments();

        if (assignments.isEmpty()) {
            return;
        }

        System.out.print("Enter assignment number to update: ");

        int number;

        try {
            number = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
            return;
        }

        if (number < 1 || number > assignments.size()) {
            System.out.println("Invalid assignment number!");
            return;
        }

        System.out.print("Enter new status (Pending/Completed): ");
        String status = sc.nextLine();

        if (!status.equalsIgnoreCase("Pending") &&
            !status.equalsIgnoreCase("Completed")) {

            System.out.println("Invalid status!");
            return;
        }

        assignments.get(number - 1).setStatus(status);

        if (saveAllAssignments()) {
            System.out.println("Assignment updated successfully!");
        } else {
            System.out.println("Could not update assignment!");
        }
    }

    // Delete assignment
    public void deleteAssignment(Scanner sc) {

        viewAssignments();

        if (assignments.isEmpty()) {
            return;
        }

        System.out.print("Enter assignment number to delete: ");

        int number;

        try {
            number = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
            return;
        }

        if (number < 1 || number > assignments.size()) {
            System.out.println("Invalid assignment number!");
            return;
        }

        assignments.remove(number - 1);

        if (saveAllAssignments()) {
            System.out.println("Assignment deleted successfully!");
        } else {
            System.out.println("Could not delete assignment!");
        }
    }

    // Search assignment
    public void searchAssignment(Scanner sc) {

        System.out.println("\n1. Search by Title");
        System.out.println("2. Search by Course");
        System.out.print("Choose option: ");

        String choice = sc.nextLine();

        if (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Invalid choice!");
            return;
        }

        System.out.print("Enter search keyword: ");
        String keyword = sc.nextLine();

        boolean found = false;

        for (Assignment a : assignments) {

            if ((choice.equals("1") &&
                a.getTitle().toLowerCase().contains(keyword.toLowerCase())) ||
                (choice.equals("2") &&
                a.getCourse().toLowerCase().contains(keyword.toLowerCase()))) {

                System.out.println("\nTitle: " + a.getTitle());
                System.out.println("Course: " + a.getCourse());
                System.out.println("Due Date: " + a.getDueDate());
                System.out.println("Priority: " + a.getPriority());
                System.out.println("Status: " + a.getStatus());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching assignment found!");
        }
    }

    // Filter assignment by priority
    public void filterByPriority(Scanner sc) {

        System.out.println("\n1. High");
        System.out.println("2. Medium");
        System.out.println("3. Low");
        System.out.print("Choose priority: ");

        String choice = sc.nextLine();
        String priority;

        switch (choice) {
            case "1":
                priority = "High";
                break;

            case "2":
                priority = "Medium";
                break;

            case "3":
                priority = "Low";
                break;

            default:
                System.out.println("Invalid choice!");
                return;
        }

        boolean found = false;

        for (Assignment a : assignments) {

            if (a.getPriority().equalsIgnoreCase(priority)) {

                System.out.println("\nTitle: " + a.getTitle());
                System.out.println("Course: " + a.getCourse());
                System.out.println("Due Date: " + a.getDueDate());
                System.out.println("Priority: " + a.getPriority());
                System.out.println("Status: " + a.getStatus());

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No assignments found with " + priority + " priority!"
            );
        }
    }

    // View upcoming assignments
    public void viewUpcomingAssignments() {

        boolean found = false;
        LocalDate today = LocalDate.now();

        System.out.println("\n===== UPCOMING ASSIGNMENTS =====");

        for (Assignment a : assignments) {

            try {
                LocalDate dueDate =
                    LocalDate.parse(a.getDueDate(), formatter);

                if (dueDate.isAfter(today) &&
                    a.getStatus().equalsIgnoreCase("Pending")) {

                    System.out.println("\nTitle: " + a.getTitle());
                    System.out.println("Course: " + a.getCourse());
                    System.out.println("Due Date: " + a.getDueDate());
                    System.out.println("Priority: " + a.getPriority());
                    System.out.println("Status: " + a.getStatus());

                    found = true;
                }

            } catch (DateTimeParseException e) {
                System.out.println(
                    "Invalid date found for: " + a.getTitle()
                );
            }
        }

        if (!found) {
            System.out.println("No upcoming assignments found!");
        }
    }

    // View overdue assignments
    public void viewOverdueAssignments() {

        boolean found = false;
        LocalDate today = LocalDate.now();

        System.out.println("\n===== OVERDUE ASSIGNMENTS =====");

        for (Assignment a : assignments) {

            try {
                LocalDate dueDate =
                    LocalDate.parse(a.getDueDate(), formatter);

                if (dueDate.isBefore(today) &&
                    a.getStatus().equalsIgnoreCase("Pending")) {

                    System.out.println("\nTitle: " + a.getTitle());
                    System.out.println("Course: " + a.getCourse());
                    System.out.println("Due Date: " + a.getDueDate());
                    System.out.println("Priority: " + a.getPriority());
                    System.out.println("Status: " + a.getStatus());
                    System.out.println("Alert: Assignment is overdue!");
                    
                    found = true;
                }

            } catch (DateTimeParseException e) {
                System.out.println(
                    "Invalid date found for: " + a.getTitle()
                );
            }
        }

        if (!found) {
            System.out.println("No overdue assignments found!");
        }
    }

    // Save updated assignment list
    private boolean saveAllAssignments() {
        return FileManager.saveAllAssignments(assignments);
    }
}
