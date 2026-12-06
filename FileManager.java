import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String USER_FILE = "users.txt";
    private static final String ASSIGNMENT_FILE = "assignments.txt";

    // Save user information
    public static boolean saveUser(User user) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(USER_FILE, true))) {

            writer.write(user.getName() + "|" +
                    user.getEmail() + "|" +
                    user.getPhone() + "|" +
                    user.getPassword());

            writer.newLine();
            return true;

        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
            return false;
        }
    }

    // Find user by email or phone
    public static User findUser(String id) {

        try (BufferedReader reader = new BufferedReader(
                new FileReader(USER_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 4 &&
                        (data[1].equalsIgnoreCase(id) ||
                         data[2].equals(id))) {

                    return new User(
                            data[0], data[1], data[2], data[3]);
                }
            }

        } catch (IOException e) {
            return null;
        }

        return null;
    }

    // Update password
    public static boolean updatePassword(String id, String newPassword) {

        List<String> users = new ArrayList<>();
        boolean found = false;

        try (BufferedReader reader = new BufferedReader(
                new FileReader(USER_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 4 &&
                        (data[1].equalsIgnoreCase(id) ||
                         data[2].equals(id))) {

                    data[3] = newPassword;
                    line = String.join("|", data);
                    found = true;
                }

                users.add(line);
            }

        } catch (IOException e) {
            return false;
        }

        if (!found) {
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(USER_FILE))) {

            for (String user : users) {
                writer.write(user);
                writer.newLine();
            }

            return true;

        } catch (IOException e) {
            return false;
        }
    }

    // Save one assignment
    public static boolean saveAssignment(Assignment assignment) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(ASSIGNMENT_FILE, true))) {

            writer.write(assignment.getTitle() + "|" +
                    assignment.getCourse() + "|" +
                    assignment.getDueDate() + "|" +
                    assignment.getPriority() + "|" +
                    assignment.getStatus());

            writer.newLine();
            return true;

        } catch (IOException e) {
            System.out.println("Error saving assignment: " + e.getMessage());
            return false;
        }
    }

    // Read all assignments
    public static List<Assignment> getAllAssignments() {

        List<Assignment> assignments = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(ASSIGNMENT_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 5) {

                    assignments.add(new Assignment(
                            data[0],
                            data[1],
                            data[2],
                            data[3],
                            data[4]));
                }
            }

        } catch (IOException e) {
            // Assignment file may not exist yet.
        }

        return assignments;
    }

    // Save all assignments after update or delete
    public static boolean saveAllAssignments(
            List<Assignment> assignments) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(ASSIGNMENT_FILE))) {

            for (Assignment assignment : assignments) {

                writer.write(assignment.getTitle() + "|" +
                        assignment.getCourse() + "|" +
                        assignment.getDueDate() + "|" +
                        assignment.getPriority() + "|" +
                        assignment.getStatus());

                writer.newLine();
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error updating assignments: " + e.getMessage());
            return false;
        }
    }
}
    
