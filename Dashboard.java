
import java.util.Scanner;
public class Dashboard {
    private AssignmentManager assignmentManager;
    private Scanner sc;
    public Dashboard(Scanner sc) {
        this.sc = sc;
        this.assignmentManager = new AssignmentManager();
    }

    public void showDashboard(User user) {

        System.out.println("\nWelcome, " + user.getName() + "!");
        boolean running = true;

        while (running) {

            System.out.println("\n===== STUDENT DASHBOARD =====");
            System.out.println("1. Add Assignment");
            System.out.println("2. View Assignments");
            System.out.println("3. Update Assignment");
            System.out.println("4. Delete Assignment");
            System.out.println("5. Search Assignment");
            System.out.println("6. Filter by Priority");
            System.out.println("7. Upcoming Assignments");
            System.out.println("8. Overdue Assignments");
            System.out.println("9. Back to Main Menu");
            System.out.println("10. Logout");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    assignmentManager.addAssignment(sc);
                    break;

                case "2":
                    assignmentManager.viewAssignments();
                    break;

                case "3":
                    assignmentManager.updateAssignment(sc);
                    break;

                case "4":
                    assignmentManager.deleteAssignment(sc);
                    break;

                case "5":
                    assignmentManager.searchAssignment(sc);
                    break;

                case "6":
                    assignmentManager.filterByPriority(sc);
                    break;

                case "7":
                    assignmentManager.viewUpcomingAssignments();
                    break;

                case "8":
                    assignmentManager.viewOverdueAssignments();
                    break;

                case "9":
                    System.out.println("Returning to Main Menu...");
                    running = false;
                    break;

                case "10":
                    System.out.println("Logout successful!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
