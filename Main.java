
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserManager userManager = new UserManager();

        boolean running = true;

        System.out.println("==================================");
        System.out.println("   STUDENT ASSIGNMENT TRACKER");
        System.out.println("==================================");

        while (running) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Forgot Password");
            System.out.println("4. Exit");
            System.out.println("5. Open GUI");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":

                    System.out.println("\n===== REGISTRATION =====");

                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter your email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter your phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    userManager.register(
                        name, email, phone, password
                    );

                    break;

                case "2":

                    System.out.println("\n===== LOGIN =====");

                    System.out.print("Enter email or phone: ");
                    String id = sc.nextLine();

                    System.out.print("Enter password: ");
                    String loginPassword = sc.nextLine();

                    User user = userManager.login(
                        id, loginPassword
                    );

                    if (user != null) {

                        Person student = new Student(
                            user.getName(),
                            user.getEmail(),
                            user.getPhone()
                        );

                        student.displayRole();

                        Dashboard dashboard = new Dashboard(sc);
                        dashboard.showDashboard(user);
                    }

                    break;

                case "3":

                    System.out.println("\n===== FORGOT PASSWORD =====");

                    System.out.print("Enter registered email or phone: ");
                    String resetId = sc.nextLine();

                    System.out.print("Enter new password: ");
                    String newPassword = sc.nextLine();

                    userManager.forgotPassword(
                        resetId, newPassword
                    );

                    break;

                case "4":

                    System.out.println(
                        "Thank you for using our project!"
                    );

                    running = false;
                    break;

                case "5":

                    System.out.println("Opening GUI...");

                    SwingUtilities.invokeLater(() -> {
                        new LoginFrame();
                    });

                    break;

                default:

                    System.out.println(
                        "Invalid choice! Try again."
                    );
            }
        }

        sc.close();
    }
}
