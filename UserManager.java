public class UserManager {

    // Registration
    public boolean register(String name, String email,
                            String phone, String password) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be empty!");
            return false;
        }

        if (!EmailValidator.isValidEmail(email)) {
            System.out.println("Invalid email address!");
            return false;
        }

        if (!EmailValidator.isValidPhone(phone)) {
            System.out.println("Invalid phone number!");
            return false;
        }

        if (!PasswordValidator.isValidPassword(password)) {
            System.out.println("Password is not strong enough!");
            return false;
        }

        if (FileManager.findUser(email) != null ||
            FileManager.findUser(phone) != null) {
            System.out.println("User already exists!");
            return false;
        }

        User user = new User(name, email, phone, password);

        if (FileManager.saveUser(user)) {
            System.out.println("Registration successful!");
            return true;
        }

        System.out.println("Registration failed!");
        return false;
    }

    // Login
    public User login(String id, String password) {

        User user = FileManager.findUser(id);

        if (user != null && user.getPassword().equals(password)) {
            System.out.println("Login successful!");
            return user;
        }

        System.out.println("Invalid email/phone or password!");
        return null;
    }

    // Forgot Password
    public boolean forgotPassword(String id, String newPassword) {

        User user = FileManager.findUser(id);

        if (user == null) {
            System.out.println("User not found!");
            return false;
        }

        if (!PasswordValidator.isValidPassword(newPassword)) {
            System.out.println("New password is not strong enough!");
            return false;
        }

        if (FileManager.updatePassword(id, newPassword)) {
            System.out.println("Password updated successfully!");
            return true;
        }

        System.out.println("Password update failed!");
        return false;
    }
}
